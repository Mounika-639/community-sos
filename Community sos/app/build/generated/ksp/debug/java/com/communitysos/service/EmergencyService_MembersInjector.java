package com.communitysos.service;

import com.communitysos.nearby.NearbyConnectionsManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class EmergencyService_MembersInjector implements MembersInjector<EmergencyService> {
  private final Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider;

  public EmergencyService_MembersInjector(
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    this.nearbyConnectionsManagerProvider = nearbyConnectionsManagerProvider;
  }

  public static MembersInjector<EmergencyService> create(
      Provider<NearbyConnectionsManager> nearbyConnectionsManagerProvider) {
    return new EmergencyService_MembersInjector(nearbyConnectionsManagerProvider);
  }

  @Override
  public void injectMembers(EmergencyService instance) {
    injectNearbyConnectionsManager(instance, nearbyConnectionsManagerProvider.get());
  }

  @InjectedFieldSignature("com.communitysos.service.EmergencyService.nearbyConnectionsManager")
  public static void injectNearbyConnectionsManager(EmergencyService instance,
      NearbyConnectionsManager nearbyConnectionsManager) {
    instance.nearbyConnectionsManager = nearbyConnectionsManager;
  }
}
