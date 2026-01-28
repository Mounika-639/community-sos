package com.communitysos.ui.registration;

import com.communitysos.data.local.DataStoreManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class RegistrationViewModel_Factory implements Factory<RegistrationViewModel> {
  private final Provider<DataStoreManager> dataStoreManagerProvider;

  public RegistrationViewModel_Factory(Provider<DataStoreManager> dataStoreManagerProvider) {
    this.dataStoreManagerProvider = dataStoreManagerProvider;
  }

  @Override
  public RegistrationViewModel get() {
    return newInstance(dataStoreManagerProvider.get());
  }

  public static RegistrationViewModel_Factory create(
      Provider<DataStoreManager> dataStoreManagerProvider) {
    return new RegistrationViewModel_Factory(dataStoreManagerProvider);
  }

  public static RegistrationViewModel newInstance(DataStoreManager dataStoreManager) {
    return new RegistrationViewModel(dataStoreManager);
  }
}
