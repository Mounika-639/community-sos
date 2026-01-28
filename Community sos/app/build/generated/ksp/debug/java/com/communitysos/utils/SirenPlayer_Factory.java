package com.communitysos.utils;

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
public final class SirenPlayer_Factory implements Factory<SirenPlayer> {
  private final Provider<Context> contextProvider;

  public SirenPlayer_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SirenPlayer get() {
    return newInstance(contextProvider.get());
  }

  public static SirenPlayer_Factory create(Provider<Context> contextProvider) {
    return new SirenPlayer_Factory(contextProvider);
  }

  public static SirenPlayer newInstance(Context context) {
    return new SirenPlayer(context);
  }
}
