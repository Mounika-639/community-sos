package com.communitysos.ui.chat;

import com.communitysos.data.local.DataStoreManager;
import com.communitysos.nearby.NearbyConnectionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class ChatViewModel_Factory implements Factory<ChatViewModel> {
  private final Provider<DataStoreManager> dataStoreManagerProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  public ChatViewModel_Factory(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    this.dataStoreManagerProvider = dataStoreManagerProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
  }

  @Override
  public ChatViewModel get() {
    return newInstance(dataStoreManagerProvider.get(), nearbyConnectionsManagerProvider.get());
  }

  public static ChatViewModel_Factory create(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    return new ChatViewModel_Factory(dataStoreManagerProvider, nearbyConnectionsManagerProvider);
  }

  public static ChatViewModel newInstance(DataStoreManager dataStoreManager,
      NearbyConnectionsManager nearbyConnectionsManager) {
    return new ChatViewModel(dataStoreManager, nearbyConnectionsManager);
  }
}
