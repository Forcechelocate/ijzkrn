#!/bin/bash
# 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh

mnm run './gradlew clean :app:bundleRelease'
fastlane supply --aab ./app/build/outputs/bundle/googlePlayRelease/app-googlePlay-release.aab --track internal


