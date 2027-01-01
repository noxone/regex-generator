config.resolve.alias = {
    ...config.resolve.alias,
    "prism-loader": require("path").resolve(__dirname, "../../../../src/libraries/prismjs/loader.js")
}

if (config.mode === "production") {
    config.output.chunkFilename = "[name].[contenthash:8].js"
}
