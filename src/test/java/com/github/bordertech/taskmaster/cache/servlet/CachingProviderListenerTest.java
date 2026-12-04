package com.github.bordertech.taskmaster.cache.servlet;

import com.github.bordertech.taskmaster.cache.CachingHelper;
import com.github.bordertech.taskmaster.cache.CachingHelperProvider;
import com.github.bordertech.taskmaster.cache.MockCachingProvider;
import javax.servlet.ServletContextEvent;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

/**
 * Unit tests for {@link CachingProviderListener}.
 */
public class CachingProviderListenerTest {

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
	public void checkContextDestroyed() {

		CachingProviderListener listener = new CachingProviderListener();
		ServletContextEvent sce = Mockito.mock(ServletContextEvent.class);
		listener.contextDestroyed(sce);

		// Check close manager was called on provider
		Mockito.verify(mockProvider).closeCacheManager();
	}

	@Test
	public void checkContextInitialised() {

		CachingProviderListener listener = new CachingProviderListener();
		ServletContextEvent sce = Mockito.mock(ServletContextEvent.class);
		listener.contextInitialized(sce);

		// Check no methods called on provider
		Mockito.verifyNoInteractions(mockProvider);
	}

}
