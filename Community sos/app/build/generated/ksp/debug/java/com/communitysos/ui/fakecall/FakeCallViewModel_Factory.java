package com.communitysos.ui.fakecall;

import android.content.Context;
import com.communitysos.data.local.DataStoreManager;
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
public final class FakeCallViewModel_Factory implements Factory<FakeCallViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<DataStoreManager> dataStoreManagerProvider;

  public FakeCallViewModel_Factory(Provider<Context> contextProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    this.contextProvider = contextProvider;
    this.dataStoreManagerProvider = dataStoreManagerProvider;
  }

  @Override
  public FakeCallViewModel get() {
    return newInstance(contextProvider.get(), dataStoreManagerProvider.get());
  }

  public static FakeCallViewModel_Factory create(Provider<Context> contextProvider,
      Provider<DataStoreManager> dataStoreManagerProvider) {
    return new FakeCallViewModel_Factory(contextProvider, dataStoreManagerProvider);
  }

  public static FakeCallViewModel newInstance(Context context, DataStoreManager dataStoreManager) {
    return new FakeCallViewModel(context, dataStoreManager);
  }
}
