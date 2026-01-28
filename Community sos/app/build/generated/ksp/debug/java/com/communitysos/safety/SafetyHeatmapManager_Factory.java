package com.communitysos.safety;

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
public final class SafetyHeatmapManager_Factory implements Factory<SafetyHeatmapManager> {
  private final Provider<Context> contextProvider;

  public SafetyHeatmapManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SafetyHeatmapManager get() {
    return newInstance(contextProvider.get());
  }

  public static SafetyHeatmapManager_Factory create(Provider<Context> contextProvider) {
    return new SafetyHeatmapManager_Factory(contextProvider);
  }

  public static SafetyHeatmapManager newInstance(Context context) {
    return new SafetyHeatmapManager(context);
  }
}
