name: build
on: [push, workflow_dispatch]

jobs:
  build:
    runs-on: ubuntu-24.04
    steps:
      - name: checkout repository
        uses: actions/checkout@v6
      - name: put files into the right folders
        run: |
          mv_if() { if [ -f "$1" ]; then mkdir -p "$2"; mv "$1" "$2/"; fi; }
          mv_if gradle-wrapper.jar gradle/wrapper
          mv_if gradle-wrapper.properties gradle/wrapper
          mv_if DashTimer.java src/client/java/com/spearcue
          mv_if ModMenuIntegration.java src/client/java/com/spearcue
          mv_if SpearDashTimerClient.java src/client/java/com/spearcue
          mv_if SpearDashTimerConfig.java src/client/java/com/spearcue
          mv_if MinecraftMixin.java src/client/java/com/spearcue/mixin
          mv_if en_us.json src/client/resources/assets/spear_dash_timer/lang
          mv_if spear_dash_timer.client.mixins.json src/client/resources
          mv_if fabric.mod.json src/main/resources
      - name: validate gradle wrapper
        uses: gradle/actions/wrapper-validation@v6
      - name: setup jdk
        uses: actions/setup-java@v5
        with:
          java-version: '25'
          distribution: 'microsoft'
      - name: make gradle wrapper executable
        run: chmod +x ./gradlew
      - name: build
        run: ./gradlew build
      - name: capture build artifacts
        uses: actions/upload-artifact@v7
        with:
          name: spear-dash-timer-jar
          path: build/libs/*.jar
