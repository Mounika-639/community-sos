package com.communitysos.di;

import android.content.Context;
import com.communitysos.nearby.NearbyConnectionsManager;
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
public final class AppModule_ProvideNearbyConnectionsManagerFactory implements Factory<NearbyConnectionsManager> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvideNearbyConnectionsManagerFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public NearbyConnectionsManager get() {
    return provideNearbyConnectionsManager(contextProvider.get());
  }

  public static AppModule_ProvideNearbyConnectionsManagerFactory create(
      Provider<Context> contextProvider) {
    return new AppModule_ProvideNearbyConnectionsManagerFactory(contextProvider);
  }

  public static NearbyConnectionsManager provideNearbyConnectionsManager(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNearbyConnectionsManager(context));
  }
}
