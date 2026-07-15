// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.compose.compiler) apply false
    jacoco
}

subprojects {
    tasks.withType<Test>().configureEach {
        testLogging {
            events("passed", "failed", "skipped")
            exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
            showStandardStreams = true
        }

        addTestListener(object : TestListener {
            override fun beforeSuite(suite: TestDescriptor) = Unit

            override fun beforeTest(testDescriptor: TestDescriptor) = Unit

            override fun afterTest(
                testDescriptor: TestDescriptor,
                result: TestResult,
            ) {
                println("✅ ${testDescriptor.className} > ${testDescriptor.name} [${result.resultType}]")
            }

            override fun afterSuite(
                suite: TestDescriptor,
                result: TestResult,
            ) = Unit
        })
    }
}

// =====================
// Shared JaCoCo Configuration
// =====================
val jacocoFileFilter = listOf(
    // Android-specific generated files
    "**/R.class",
    "**/R$*.class",
    "**/BuildConfig.*",
    "**/Manifest*.*",
    "**/resources/**",
    "**/values/**",

    // Test files
    "**/*Test*.*",
    "**/*Test$*.*",
    "**/androidTest/**",
    "**/test/**",

    // Hilt/Dagger-generated code
    "**/hilt_aggregated_deps/**",
    "**/dagger/hilt/internal/**",
    "**/dagger/hilt/android/internal/**",
    "**/*_MembersInjector.class",
    "**/Dagger*Component.class",
    "**/*Module_*Factory.class",
    "**/*_Factory.class",
    "**/*_Provide*Factory.class",
    "**/*_Impl.class",

    // Kotlin generated classes
    "**/*\$Lambda$*.*",
    "**/*\$inlined$*.*",
    "**/*\$*.*",
    "**/Companion.class",

    // Navigation safe args (generated)
    "**/*Directions*.class",
    "**/*Args.class",

    // Jetpack Compose compiler-generated
    "**/*Preview*.*",
    "**/*ComposableSingletons*.*",

    // Room and other annotation processors
    "**/*_Impl.class",
    "**/*Serializer.class",

    // Misc
    "android/**/*.*",

    // Project specific exclusions
    "**/di/**",
    "**/state/**",
    "**/request/**",
    "**/response/**",
    "**/navigation/**",
    "**/theme/**",
    "**/compose/**",
)

// =====================
// Jacoco Report Task
// =====================
tasks.register<JacocoReport>("jacocoFullCoverageReportAllModules") {
    group = "Reports"
    description = "Generate Jacoco coverage reports (Unit + Instrumented) for all modules"

    val javaClasses = mutableListOf<FileTree>()
    val kotlinClasses = mutableListOf<FileTree>()
    val javaSrc = mutableListOf<String>()
    val kotlinSrc = mutableListOf<String>()
    val execution = mutableListOf<FileTree>()

    rootProject.subprojects.forEach { proj ->
        proj.tasks.findByName("testDebugUnitTest")?.let { dependsOn(it) }
        proj.tasks.findByName("connectedDebugAndroidTest")?.let { dependsOn(it) }

        val buildDir = proj.layout.buildDirectory.get().asFile
        javaClasses.add(proj.fileTree("${buildDir}/intermediates/javac/debug") {
            exclude(jacocoFileFilter)
        })

        kotlinClasses.add(proj.fileTree("${buildDir}/tmp/kotlin-classes/debug") {
            exclude(jacocoFileFilter)
        })

        javaSrc.add("${proj.projectDir}/src/main/java")
        kotlinSrc.add("${proj.projectDir}/src/main/kotlin")

        execution.add(proj.fileTree(buildDir) {
            include(
                "outputs/unit_test_code_coverage/debugUnitTest/testDebugUnitTest.exec",
                "outputs/code_coverage/debugAndroidTest/connected/**/*.ec"
            )
        })
    }

    sourceDirectories.setFrom(files(javaSrc + kotlinSrc))
    classDirectories.setFrom(files(javaClasses + kotlinClasses))
    executionData.setFrom(files(execution))

    reports {
        xml.required.set(true)
        html.required.set(true)
        csv.required.set(false)
        html.outputLocation.set(layout.buildDirectory.dir("coverage-report"))
        xml.outputLocation.set(layout.buildDirectory.file("coverage-report/jacoco.xml"))
    }

    doLast {
        println("✅ Coverage report generated at:")
        println("📄 HTML: file://${reports.html.outputLocation.get()}/index.html")
        println("📄 XML:  file://${reports.xml.outputLocation.get().asFile}")
    }
}

// =============================
// CI Coverage Summary Task
// =============================
tasks.register("jacocoCoveragePercentage") {
    group = "verification"
    description = "Runs JaCoCo report and prints coverage percentage to GitHub Actions summary."
    dependsOn("jacocoFullCoverageReportAllModules")

    val reportFileProvider = layout.buildDirectory.file("coverage-report/jacoco.xml")

    doLast {
        val reportFile = reportFileProvider.get().asFile
        val summaryFile = System.getenv("GITHUB_STEP_SUMMARY")

        fun publishSummary(markdown: String) {
            println(markdown)
            summaryFile?.let { path ->
                java.io.File(path).appendText("$markdown\n")
            }
        }

        if (!reportFile.exists()) {
            publishSummary(
                """
                ## 📊 JaCoCo Coverage Report

                Coverage report was not generated or could not be located.
                
                ### Notes
                - Check workflow logs and the `test-results` artifact for details.
                """.trimIndent(),
            )
            return@doLast
        }

        val documentBuilder = javax.xml.parsers.DocumentBuilderFactory.newInstance().apply {
            isNamespaceAware = false
            setFeature("http://apache.org/xml/features/disallow-doctype-decl", false)
            setFeature("http://xml.org/sax/features/external-general-entities", false)
            setFeature("http://xml.org/sax/features/external-parameter-entities", false)
            setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false)
            isXIncludeAware = false
            setExpandEntityReferences(false)
        }.newDocumentBuilder()
        val document = documentBuilder.parse(reportFile)
        var instructionCounterFound = false
        var missed = 0L
        var covered = 0L

        val reportRoot = document.documentElement
        val childNodes = reportRoot.childNodes

        for (index in 0 until childNodes.length) {
            val counter = childNodes.item(index) as? org.w3c.dom.Element ?: continue
            if (counter.tagName != "counter") continue
            if (counter.getAttribute("type") == "INSTRUCTION") {
                missed = counter.getAttribute("missed").toLongOrNull() ?: 0L
                covered = counter.getAttribute("covered").toLongOrNull() ?: 0L
                instructionCounterFound = true
                break
            }
        }

        if (!instructionCounterFound) {
            publishSummary(
                """
                ## 📊 JaCoCo Coverage Report

                The JaCoCo XML report was generated, but the `INSTRUCTION` counter could not be found.
                """.trimIndent(),
            )
            return@doLast
        }

        val total = covered + missed
        val percentage = if (total == 0L) 0.0 else covered * 100.0 / total

        publishSummary(
            """
            ## 📊 JaCoCo Coverage Report

            | Metric | Value |
            |--------|-------|
            | Coverage | ${"%.2f".format(percentage)}% |
            | Covered Instructions | ${"%,d".format(covered)} |
            | Missed Instructions | ${"%,d".format(missed)} |
            | Total Instructions | ${"%,d".format(total)} |

            ### Notes
            - Full HTML and XML reports are available in the `jacoco-coverage-reports` workflow artifact.
            """.trimIndent(),
        )
    }
}

// =============================
// Run-All Test + Report Task
// =============================
tasks.register("runAllCoverageAndReport") {
    group = "Verification"
    description = "Runs unit + UI tests across all modules and generates a full Jacoco report"

    val testTaskPaths = mutableListOf<String>()

    rootProject.subprojects.forEach { proj ->
        proj.tasks.matching { it.name == "testDebugUnitTest" }.forEach {
            testTaskPaths.add(it.path)
        }
        proj.tasks.matching { it.name == "createDebugCoverageReport" }.forEach {
            testTaskPaths.add(it.path)
        }
    }

    dependsOn(testTaskPaths)
    dependsOn("jacocoFullCoverageReportAllModules")

    doFirst {
        println("Running test tasks:")
        testTaskPaths.forEach { println(" - $it") }
    }
}
