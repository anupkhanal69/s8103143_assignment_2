package androidx.databinding;

public class DataBinderMapperImpl extends MergedDataBinderMapper {
  DataBinderMapperImpl() {
    addMapper(new au.edu.vu.assignment2.DataBinderMapperImpl());
  }
}
