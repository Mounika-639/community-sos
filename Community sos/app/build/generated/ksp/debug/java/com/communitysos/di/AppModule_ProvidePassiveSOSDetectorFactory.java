package com.communitysos.di;

import android.content.Context;
import com.communitysos.passive.PassiveSOSDetector;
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
public final class AppModule_ProvidePassiveSOSDetectorFactory implements Factory<PassiveSOSDetector> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvidePassiveSOSDetectorFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public PassiveSOSDetector get() {
    return providePassiveSOSDetector(contextProvider.get());
  }

  public static AppModule_ProvidePassiveSOSDetectorFactory create(
      Provider<Context> contextProvider) {
    return new AppModule_ProvidePassiveSOSDetectorFactory(contextProvider);
  }

  public static PassiveSOSDetector providePassiveSOSDetector(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePassiveSOSDetector(context));
  }
}
