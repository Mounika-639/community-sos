package com.communitysos.ui.toolkit;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class EmergencyToolkitViewModel_Factory implements Factory<EmergencyToolkitViewModel> {
  private final Provider<Context> contextProvider;

  public EmergencyToolkitViewModel_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public EmergencyToolkitViewModel get() {
    return newInstance(contextProvider.get());
  }

  public static EmergencyToolkitViewModel_Factory create(Provider<Context> contextProvider) {
    return new EmergencyToolkitViewModel_Factory(contextProvider);
  }

  public static EmergencyToolkitViewModel newInstance(Context context) {
    return new EmergencyToolkitViewModel(context);
  }
}
