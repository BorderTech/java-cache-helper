package com.github.bordertech.taskmaster.cache;

import java.util.concurrent.TimeUnit;
import javax.cache.configuration.Configuration;
import javax.cache.expiry.Duration;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

/**
 * Unit tests for {@link CachingHelper}.
 */
public class CachingHelperTest {

	private CachingHelperProvider mockProvider;

	@Before
	public void setup() {
		MockCachingProvider provider = (MockCachingProvider) CachingHelper.getProvider();
		mockProvider = Mockito.mock(CachingHelperProvider.class);
		provider.setBacking(mockProvider);
	}

	@After
	public void teardown() throws NoSuchFieldException {
		MockCachingProvider provider = (MockCachingProvider) CachingHelper.getProvider();
		provider.setBacking(null);
	}

	@Test
	public void checkCloseCacheManager() {
		CachingHelper.closeCacheManager();
		// Check close manager was called on provider
		Mockito.verify(mockProvider).closeCacheManager();
	}

	@Test
	public void checkGetCache() {
		CachingHelper.getOrCreateCache("mycache", String.class, Integer.class);
		// Check provider called correctly
		Mockito.verify(mockProvider).getOrCreateCache("mycache", String.class, Integer.class);
	}

	@Test
	public void checkGetCacheWithDuration() {
		Duration duration = new Duration(TimeUnit.MINUTES, 100);
		CachingHelper.getOrCreateCache("mycache", String.class, Integer.class, duration);
		// Check provider called correctly
		Mockito.verify(mockProvider).getOrCreateCache("mycache", String.class, Integer.class, duration);
	}

	@Test
	public void checkGetCacheWithConfiguration() {
		Configuration<String, Integer> config = Mockito.mock(Configuration.class);
		CachingHelper.getOrCreateCache("mycache", String.class, Integer.class, config);
		// Check provider called correctly
		Mockito.verify(mockProvider).getOrCreateCache("mycache", String.class, Integer.class, config);
	}

}
