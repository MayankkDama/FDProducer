import com.fd.producer.isLinuxOrMacOS
import com.fd.producer.isWindowsOS
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.Copy
import org.gradle.api.tasks.Delete
import org.gradle.api.tasks.Exec

class GitHooksConventionPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {

        tasks.register("copyGitHooks", Copy::class.java) {
            description = "Copies the git hooks from /git-hooks to the /.git/hooks folder."
            group = "git hooks"
            from("$rootDir/git-hooks/") {
                include("**/*.sh")
                rename("(.*).sh", "$1")
            }
            into("$rootDir/.git/hooks")
        }

        tasks.register("installGitHooks", Exec::class.java) {
            description = "Installs the pre-commit git hooks from /git-hooks."
            group = "git hooks"
            workingDir(rootDir)
            if (isLinuxOrMacOS()) {
                commandLine("chmod")
                args("-R", "+x", ".git/hooks/")
            } else if (isWindowsOS()) {
                commandLine("cmd")
                args(".git/hooks/")
            }
            onlyIf {
                isLinuxOrMacOS() || isWindowsOS()
            }
            dependsOn(tasks.named("copyGitHooks"))
            doLast {
                println("***** Git hooks installed successfully. *****")
            }
        }

        tasks.register("deleteGitHooks", Delete::class.java) {
            description = "Delete the pre-commit git hooks."
            group = "git hooks"
            delete(fileTree(".git/hooks/"))
        }
    }
}
