class LRUCache {
    private Map<Integer, Integer> cache;
    private final int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > LRUCache.this.capacity;
            }
        };
    }
    
    public int get(int key) {
        // seems like standard get, if not exist return -1
        return cache.getOrDefault(key, -1);
    }
    
    public void put(int key, int value) {
        // standard put, but if it exceeds the cache's capacity, evict the least recently used key-value
        cache.put(key, value);
    }
}
