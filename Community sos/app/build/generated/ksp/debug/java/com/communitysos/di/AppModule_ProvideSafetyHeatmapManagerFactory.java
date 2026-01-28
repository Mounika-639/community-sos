package com.communitysos.di;

import android.content.Context;
import com.communitysos.safety.SafetyHeatmapManager;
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
public final class AppModule_ProvideSafetyHeatmapManagerFactory implements Factory<SafetyHeatmapManager> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvideSafetyHeatmapManagerFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SafetyHeatmapManager get() {
    return provideSafetyHeatmapManager(contextProvider.get());
  }

  public static AppModule_ProvideSafetyHeatmapManagerFactory create(
      Provider<Context> contextProvider) {
    return new AppModule_ProvideSafetyHeatmapManagerFactory(contextProvider);
  }

  public static SafetyHeatmapManager provideSafetyHeatmapManager(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSafetyHeatmapManager(context));
  }
}
