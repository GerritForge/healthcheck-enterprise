load(
    "@com_googlesource_gerrit_bazlets//:gerrit_plugin.bzl",
    "gerrit_plugin",
    "gerrit_plugin_tests",
)

PLUGIN = "healthcheck-enterprise"

gerrit_plugin(
    srcs = glob(["src/main/java/**/*.java"]),
    manifest_entries = [
        "Gerrit-PluginName: " + PLUGIN,
        "Gerrit-Module: com.gerritforge.gerrit.plugins.healthcheck.enterprise.EnterpriseModule",
        "Gerrit-HttpModule: com.gerritforge.gerrit.plugins.healthcheck.enterprise.EnterpriseHttpModule",
        "Gerrit-ApiModule: com.googlesource.gerrit.plugins.healthcheck.HealthCheckExtensionApiModule",
    ],
    plugin = PLUGIN,
    resources = glob(["src/main/resources/**/*"]),
    deps = [
        "//plugins/gerrit-bsl-license",
        "//plugins/healthcheck",
    ],
)

gerrit_plugin_tests(
    srcs = glob(["src/test/java/**/*.java"]),
    plugin = PLUGIN,
    deps = ["//plugins/healthcheck"],
)
