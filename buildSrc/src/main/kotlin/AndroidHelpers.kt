
import com.android.build.api.dsl.CommonExtension

/**
 * Alias for the generic CommonExtension with all 6 type parameters
 * Works for both Application and Library modules
 */
// FIXED
typealias CommonAndroidExtension = CommonExtension<*, *, *, *, *, *>
