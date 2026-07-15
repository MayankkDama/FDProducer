#!/usr/bin/env bash
echo "Running pre-commit hooks..."

OUTPUT="/tmp/git-pre-commit-hook-report"
./gradlew lint detekt --daemon > $OUTPUT
EXIT_CODE=$?
if [ $EXIT_CODE -ne 0 ]; then
  cat $OUTPUT
  rm $OUTPUT
  echo "***********************************************"
  echo "            Pre-commit hooks failed            "
  echo " Please fix the above issues before committing "
  echo "***********************************************"
  exit $EXIT_CODE
else
  rm ${OUTPUT}
  echo "*********************************************"
  echo "         Pre-commit hooks succeeded          "
  echo "*********************************************"
fi
