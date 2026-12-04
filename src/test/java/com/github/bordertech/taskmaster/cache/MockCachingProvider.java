package com.github.bordertech.taskmaster.cache;

import javax.cache.Cache;
import javax.cache.CacheManager;
import javax.cache.configuration.Configuration;
import javax.cache.expiry.Duration;

/**
 * Mock caching provider used by tests that allows the actual backing provider to be set dynamically.
 */
public class MockCachingProvider implements CachingHelperProvider {

	private CachingHelperProvider backing;

	/**
	 *
	 * @param backing the mock caching provider
	 */
	public void setBacking(final CachingHelperProvider backing) {
		this.backing = backing;
	}

	@Override
	public CacheManager getCacheManager() {
		return backing.getCacheManager();
	}

	@Override
	public void closeCacheManager() {
		backing.closeCacheManager();
	}

	@Override
	public <K, V> Cache<K, V> getOrCreateCache(String name, Class<K> keyClass, Class<V> valueClass) {
		return backing.getOrCreateCache(name, keyClass, valueClass);
	}

	@Override
	public <K, V> Cache<K, V> getOrCreateCache(String name, Class<K> keyClass, Class<V> valueClass, Duration duration) {
		return backing.getOrCreateCache(name, keyClass, valueClass, duration);
	}

	@Override
	public <K, V> Cache<K, V> getOrCreateCache(String name, Class<K> keyClass, Class<V> valueClass, Configuration<K, V> config) {
		return backing.getOrCreateCache(name, keyClass, valueClass, config);
	}

}
