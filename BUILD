load(
    "//tools/bzl:plugin.bzl",
    "PLUGIN_DEPS",
    "PLUGIN_TEST_DEPS",
    "gerrit_plugin",
)
load("//tools/bzl:junit.bzl", "junit_tests")

gerrit_plugin(
    name = "healthcheck-enterprise",
    srcs = glob(["src/main/java/**/*.java"]),
    manifest_entries = [
        "Gerrit-PluginName: healthcheck-enterprise",
        "Gerrit-Module: com.gerritforge.gerrit.plugins.healthcheck.enterprise.EnterpriseModule",
        "Gerrit-HttpModule: com.gerritforge.gerrit.plugins.bsl.HttpModule",
        "Gerrit-ApiModule: com.googlesource.gerrit.plugins.healthcheck.HealthCheckExtensionApiModule",
    ],
    resources = glob(["src/main/resources/**/*"]),
    deps = [
<<<<<<< PATCH SET (72d5a968488395609351c1fd593576ba173b0112 Redirect admin users to GerritForge's BSL awareness page)
        "//plugins/gerrit-bsl-license",
=======
>>>>>>> BASE      (d68fe3861c3ee5c10f210232bf08ece8c9eecc17 Merge branch 'stable-3.13')
        "//plugins/healthcheck",
    ],
)

junit_tests(
    name = "healthcheck-enterprise_tests",
    srcs = glob(
        [
            "src/test/java/**/*Test.java",
        ],
        exclude = ["src/test/java/**/Abstract*.java"],
    ),
    resources = glob(["src/test/resources/**/*"]),
    deps = [
        ":healthcheck-enterprise__plugin_test_deps",
        "//plugins/healthcheck",
    ],
)

java_library(
    name = "healthcheck-enterprise__plugin_test_deps",
    testonly = 1,
    srcs = glob(
        ["src/test/java/**/*.java"],
        exclude = [
            "src/test/java/**/*Test.java",
            "src/test/java/**/*IT.java",
        ],
    ),
    visibility = ["//visibility:public"],
    exports = PLUGIN_DEPS + PLUGIN_TEST_DEPS + [
        ":healthcheck-enterprise__plugin",
        "//plugins/healthcheck",
    ],
    deps = PLUGIN_DEPS + PLUGIN_TEST_DEPS + [
        ":healthcheck-enterprise__plugin",
        "//plugins/healthcheck",
    ],
)
