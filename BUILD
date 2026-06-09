load(
    "@com_googlesource_gerrit_bazlets//:gerrit_plugin.bzl",
    "gerrit_plugin",
    "gerrit_plugin_tests",
)

gerrit_plugin(
    name = "healthcheck-enterprise",
    srcs = glob(["src/main/java/**/*.java"]),
    manifest_entries = [
        "Gerrit-PluginName: healthcheck-enterprise",
        "Gerrit-Module: com.gerritforge.gerrit.plugins.healthcheck.enterprise.EnterpriseModule",
        "Gerrit-HttpModule: com.googlesource.gerrit.plugins.healthcheck.HttpModule",
        "Gerrit-ApiModule: com.googlesource.gerrit.plugins.healthcheck.HealthCheckExtensionApiModule",
    ],
    resources = glob(["src/main/resources/**/*"]),
    deps = ["//plugins/healthcheck"],
)

gerrit_plugin_tests(
    name = "healthcheck-enterprise_tests",
    srcs = glob(["src/test/java/**/*.java"]),
    plugin = "healthcheck-enterprise",
    deps = ["//plugins/healthcheck"],
)
