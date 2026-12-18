@file:Suppress("ClassName", "ObjectPropertyName", "RemoveRedundantBackticks")

import kotlin.jvm.JvmName
import lexicon.* // https://github.com/thousandyears/Lexicon

public val `test`: L_test = L_test("test")

public class L_test(id: String) : L(id), I_test
public interface I_test : I
public val I_test.`one`: L_test_one get() = L_test_one("${`__`}.one")
@get:JvmName("K_test_one") public val K<I_test>.`one`: K<L_test_one> get() = K(`___`.`one`, `____`)
public val I_test.`two`: L_test_two get() = L_test_two("${`__`}.two")
@get:JvmName("K_test_two") public val K<I_test>.`two`: K<L_test_two> get() = K(`___`.`two`, `____`)
public val I_test.`type`: L_test_type get() = L_test_type("${`__`}.type")
@get:JvmName("K_test_type") public val K<I_test>.`type`: K<L_test_type> get() = K(`___`.`type`, `____`)
public class L_test_one(id: String) : L(id), I_test_one
public interface I_test_one : I_test_type_odd
public val I_test_one.`more`: L_test_one_more get() = L_test_one_more("${`__`}.more")
@get:JvmName("K_test_one_more") public val K<I_test_one>.`more`: K<L_test_one_more> get() = K(`___`.`more`, `____`)
public val I_test_one.`fine`: L_test_one_fine get() = `good`
@get:JvmName("K_test_one_fine") public val K<I_test_one>.`fine`: K<L_test_one_fine> get() = `good`
public typealias L_test_one_fine = L_test_type_odd_good
public class L_test_one_more(id: String) : L(id), I_test_one_more
public interface I_test_one_more : I
public val I_test_one_more.`time`: L_test_one_more_time get() = L_test_one_more_time("${`__`}.time")
@get:JvmName("K_test_one_more_time") public val K<I_test_one_more>.`time`: K<L_test_one_more_time> get() = K(`___`.`time`, `____`)
public class L_test_one_more_time(id: String) : L(id), I_test_one_more_time
public interface I_test_one_more_time : I_test
public class L_test_two(id: String) : L(id), I_test_two
public interface I_test_two : I_test_type_even
public val I_test_two.`timing`: L_test_two_timing get() = L_test_two_timing("${`__`}.timing")
@get:JvmName("K_test_two_timing") public val K<I_test_two>.`timing`: K<L_test_two_timing> get() = K(`___`.`timing`, `____`)
public class L_test_two_timing(id: String) : L(id), I_test_two_timing
public interface I_test_two_timing : I
public class L_test_type(id: String) : L(id), I_test_type
public interface I_test_type : I
public val I_test_type.`even`: L_test_type_even get() = L_test_type_even("${`__`}.even")
@get:JvmName("K_test_type_even") public val K<I_test_type>.`even`: K<L_test_type_even> get() = K(`___`.`even`, `____`)
public val I_test_type.`odd`: L_test_type_odd get() = L_test_type_odd("${`__`}.odd")
@get:JvmName("K_test_type_odd") public val K<I_test_type>.`odd`: K<L_test_type_odd> get() = K(`___`.`odd`, `____`)
public class L_test_type_even(id: String) : L(id), I_test_type_even
public interface I_test_type_even : I
public val I_test_type_even.`no`: L_test_type_even_no get() = L_test_type_even_no("${`__`}.no")
@get:JvmName("K_test_type_even_no") public val K<I_test_type_even>.`no`: K<L_test_type_even_no> get() = K(`___`.`no`, `____`)
public val I_test_type_even.`bad`: L_test_type_even_bad get() = `no`.`good`
@get:JvmName("K_test_type_even_bad") public val K<I_test_type_even>.`bad`: K<L_test_type_even_bad> get() = `no`.`good`
public typealias L_test_type_even_bad = L_test_type_even_no_good
public class L_test_type_even_no(id: String) : L(id), I_test_type_even_no
public interface I_test_type_even_no : I
public val I_test_type_even_no.`good`: L_test_type_even_no_good get() = L_test_type_even_no_good("${`__`}.good")
@get:JvmName("K_test_type_even_no_good") public val K<I_test_type_even_no>.`good`: K<L_test_type_even_no_good> get() = K(`___`.`good`, `____`)
public class L_test_type_even_no_good(id: String) : L(id), I_test_type_even_no_good
public interface I_test_type_even_no_good : I
public class L_test_type_odd(id: String) : L(id), I_test_type_odd
public interface I_test_type_odd : I
public val I_test_type_odd.`good`: L_test_type_odd_good get() = L_test_type_odd_good("${`__`}.good")
@get:JvmName("K_test_type_odd_good") public val K<I_test_type_odd>.`good`: K<L_test_type_odd_good> get() = K(`___`.`good`, `____`)
public class L_test_type_odd_good(id: String) : L(id), I_test_type_odd_good
public interface I_test_type_odd_good : I
