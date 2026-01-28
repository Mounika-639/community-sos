package com.communitysos.ui.familycontacts;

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
public final class FamilyContactsViewModel_Factory implements Factory<FamilyContactsViewModel> {
  private final Provider<DataStoreManager> dataStoreManagerProvider;

  private final Provider<Context> contextProvider;

  public FamilyContactsViewModel_Factory(Provider<DataStoreManager> dataStoreManagerProvider,
      Provider<Context> contextProvider) {
    this.dataStoreManagerProvider = dataStoreManagerProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public FamilyContactsViewModel get() {
    return newInstance(dataStoreManagerProvider.get(), contextProvider.get());
  }

  public static FamilyContactsViewModel_Factory create(
      Provider<DataStoreManager> dataStoreManagerProvider, Provider<Context> contextProvider) {
    return new FamilyContactsViewModel_Factory(dataStoreManagerProvider, contextProvider);
  }

  public static FamilyContactsViewModel newInstance(DataStoreManager dataStoreManager,
      Context context) {
    return new FamilyContactsViewModel(dataStoreManager, context);
  }
}
