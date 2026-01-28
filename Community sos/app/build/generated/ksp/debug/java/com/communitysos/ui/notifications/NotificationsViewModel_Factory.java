package com.communitysos.ui.notifications;

import com.communitysos.data.local.DataStoreManager;
import com.communitysos.location.LocationManager;
import com.communitysos.nearby.NearbyConnectionsManager;
import com.communitysos.notification.NotificationHelper;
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
public final class NotificationsViewModel_Factory implements Factory<NotificationsViewModel> {
  private final Provider<DataStoreManager> dataStoreManagerProvider;

  private final Provider<LocationManager> locationManagerProvider;

  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  public NotificationsViewModel_Factory(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<LocationManager> locationManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<NotificationHelper> notificationHelperProvider) {
    this.dataStoreManagerProvider = dataStoreManagerProvider;
    this.locationManagerProvider = locationManagerProvider;
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
    this.notificationHelperProvider = notificationHelperProvider;
  }

  @Override
  public NotificationsViewModel get() {
    return newInstance(dataStoreManagerProvider.get(), locationManagerProvider.get(), nearbyConnectionsManagerProvider.get(), notificationHelperProvider.get());
  }

  public static NotificationsViewModel_Factory create(
      Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<LocationManager> locationManagerProvider,
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider,
      Provider<NotificationHelper> notificationHelperProvider) {
    return new NotificationsViewModel_Factory(dataStoreManagerProvider, locationManagerProvider, nearbyConnectionsManagerProvider, notificationHelperProvider);
  }

  public static NotificationsViewModel newInstance(DataStoreManager dataStoreManager,
      LocationManager locationManager, NearbyConnectionsManager nearbyConnectionsManager,
      NotificationHelper notificationHelper) {
    return new NotificationsViewModel(dataStoreManager, locationManager, nearbyConnectionsManager, notificationHelper);
  }
}
