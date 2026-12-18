@file:Suppress("ClassName", "ObjectPropertyName", "RemoveRedundantBackticks")

import kotlin.jvm.JvmName
import lexicon.* // https://github.com/thousandyears/Lexicon

public val `object`: L_object = L_object("object")

public class L_object(id: String) : L(id), I_object
public interface I_object : I
public val I_object.`in`: L_object_in get() = L_object_in("${`__`}.in")
@get:JvmName("K_object_in") public val K<I_object>.`in`: K<L_object_in> get() = K(`___`.`in`, `____`)
public class L_object_in(id: String) : L(id), I_object_in
public interface I_object_in : I
