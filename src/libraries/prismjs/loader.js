let prismPromise
const pending = new WeakSet()

function loadPrism() {
    // Disable Prism's automatic scan of every code block, including collapsed cards.
    window.Prism = { manual: true }
    return Promise.all([
        import(/* webpackChunkName: "prism" */ "./prismjs.js"),
        import(/* webpackChunkName: "prism" */ "./prismjs.css")
    ]).then(([module]) => module.default)
}

export async function highlightElement(element) {
    // Prism reads the latest text when the chunk arrives, even after several edits.
    if (pending.has(element)) return
    pending.add(element)
    try {
        prismPromise ??= loadPrism()
        const prism = await prismPromise
        prism.highlightElement(element)
    } catch (error) {
        // Keep the plain text readable and allow a later attempt to retry.
        prismPromise = undefined
        console.warn("Could not highlight code", error)
    } finally {
        pending.delete(element)
    }
}
