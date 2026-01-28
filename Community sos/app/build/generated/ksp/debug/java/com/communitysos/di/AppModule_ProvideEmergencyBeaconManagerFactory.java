package com.communitysos.di;

import android.content.Context;
import com.communitysos.beacon.EmergencyBeaconManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideEmergencyBeaconManagerFactory implements Factory<EmergencyBeaconManager> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvideEmergencyBeaconManagerFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public EmergencyBeaconManager get() {
    return provideEmergencyBeaconManager(contextProvider.get());
  }

  public static AppModule_ProvideEmergencyBeaconManagerFactory create(
      Provider<Context> contextProvider) {
    return new AppModule_ProvideEmergencyBeaconManagerFactory(contextProvider);
  }

  public static EmergencyBeaconManager provideEmergencyBeaconManager(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideEmergencyBeaconManager(context));
  }
}
