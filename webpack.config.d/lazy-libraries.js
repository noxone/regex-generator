const libraries = require("path").resolve(__dirname, "../../../../src/libraries")
config.resolve.alias = {
    ...config.resolve.alias,
    "prism-loader": libraries + "/prismjs/loader.js",
    "driver-loader": libraries + "/driver-loader.js",
    // The loader lives outside the generated Kotlin/JS npm project.
    "driver.js": require("path").dirname(require.resolve("driver.js/package.json"))
}

if (config.mode === "production") {
    config.output.chunkFilename = "[name].[contenthash:8].js"
}
