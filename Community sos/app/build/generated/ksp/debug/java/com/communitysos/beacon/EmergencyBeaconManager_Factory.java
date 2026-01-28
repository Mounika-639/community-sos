package com.communitysos.beacon;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class EmergencyBeaconManager_Factory implements Factory<EmergencyBeaconManager> {
  private final Provider<Context> contextProvider;

  public EmergencyBeaconManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public EmergencyBeaconManager get() {
    return newInstance(contextProvider.get());
  }

  public static EmergencyBeaconManager_Factory create(Provider<Context> contextProvider) {
    return new EmergencyBeaconManager_Factory(contextProvider);
  }

  public static EmergencyBeaconManager newInstance(Context context) {
    return new EmergencyBeaconManager(context);
  }
}
