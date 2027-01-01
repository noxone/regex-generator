export async function load(steps) {
    const [definitions, { default: Driver }] = await Promise.all([
        steps,
        import(/* webpackChunkName: "driver" */ "driver.js"),
        import(/* webpackChunkName: "driver" */ "driver.js/dist/driver.min.css")
    ])
    const driver = new Driver({ className: "rg-guide" })
    return startStep => {
        driver.reset()
        driver.defineSteps(definitions)
        driver.start(startStep)
    }
}
