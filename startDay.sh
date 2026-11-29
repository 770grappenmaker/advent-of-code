#!/usr/bin/env bash

set -e

shopt -s extglob
TARGET=(util/build/libs/@(*-input.jar))

if [ ! -f "${TARGET[0]}" ]; then
  echo "Still have to compile, oh no this costs time!"
  if [ ! -f ./gradlew ]; then
    gradle :util:build
  else
    ./gradlew :util:build
  fi
fi

while getopts "s" o; do
    case "$o" in
        s)
            s="1"
            ;;
        *)
            echo "Unrecognized opt $o"
            exit 1
            ;;
    esac
done

shift $((OPTIND-1))

if [ ! -n "$s" ]; then
    echo "Waiting 15 seconds..."
    sleep 15
fi

TARGET=(util/build/libs/@(*-input.jar))
java -cp "${TARGET[0]}" com.grappenmaker.aoc.InputKt $@