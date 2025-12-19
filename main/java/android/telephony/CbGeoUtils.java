package android.telephony;

import android.annotation.SystemApi;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.telephony.CbGeoUtils;
import android.text.TextUtils;
import android.util.NtpTrustedTime;
import com.android.internal.telephony.util.TelephonyUtils;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@SystemApi
/* loaded from: classes3.dex */
public class CbGeoUtils {
    private static final String CIRCLE_SYMBOL = "circle";
    public static final int EARTH_RADIUS_METER = 6371000;
    public static final double EPS = 1.0E-7d;
    public static final int GEOMETRY_TYPE_CIRCLE = 3;
    public static final int GEOMETRY_TYPE_POLYGON = 2;
    public static final int GEO_FENCING_MAXIMUM_WAIT_TIME = 1;
    private static final String POLYGON_SYMBOL = "polygon";
    private static final String TAG = "CbGeoUtils";

    public interface Geometry {
        boolean contains(LatLng latLng);
    }

    private CbGeoUtils() {
    }

    public static class LatLng {
        public final double lat;
        public final double lng;

        public LatLng(double lat, double lng) {
            this.lat = lat;
            this.lng = lng;
        }

        public LatLng subtract(LatLng p) {
            return new LatLng(this.lat - p.lat, this.lng - p.lng);
        }

        public double distance(LatLng p) {
            double dlat = Math.sin(Math.toRadians(this.lat - p.lat) * 0.5d);
            double dlng = Math.sin(Math.toRadians(this.lng - p.lng) * 0.5d);
            double x = (dlat * dlat) + (dlng * dlng * Math.cos(Math.toRadians(this.lat)) * Math.cos(Math.toRadians(p.lat)));
            return Math.atan2(Math.sqrt(x), Math.sqrt(1.0d - x)) * 2.0d * 6371000.0d;
        }

        public String toString() {
            return NavigationBarInflaterView.KEY_CODE_START + this.lat + "," + this.lng + NavigationBarInflaterView.KEY_CODE_END;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof LatLng)) {
                return false;
            }
            LatLng l = (LatLng) o;
            return this.lat == l.lat && this.lng == l.lng;
        }
    }

    public static class Polygon implements Geometry {
        private static final double SCALE = 1000.0d;
        private final LatLng mOrigin;
        private final List<Point> mScaledVertices;
        private final List<LatLng> mVertices;

        public Polygon(List<LatLng> vertices) {
            this.mVertices = vertices;
            int idx = 0;
            for (int i = 1; i < vertices.size(); i++) {
                if (vertices.get(i).lng < vertices.get(idx).lng) {
                    idx = i;
                }
            }
            this.mOrigin = vertices.get(idx);
            this.mScaledVertices = (List) vertices.stream().map(new Function() { // from class: android.telephony.CbGeoUtils$Polygon$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f$0.lambda$new$0((CbGeoUtils.LatLng) obj);
                }
            }).collect(Collectors.toList());
        }

        public List<LatLng> getVertices() {
            return this.mVertices;
        }

        @Override // android.telephony.CbGeoUtils.Geometry
        public boolean contains(LatLng latLng) {
            Point p = lambda$new$0(latLng);
            int n = this.mScaledVertices.size();
            int windingNumber = 0;
            for (int i = 0; i < n; i++) {
                Point a = this.mScaledVertices.get(i);
                Point b = this.mScaledVertices.get((i + 1) % n);
                int ccw = CbGeoUtils.sign(crossProduct(b.subtract(a), p.subtract(a)));
                if (ccw == 0) {
                    if (Math.min(a.x, b.x) <= p.x && p.x <= Math.max(a.x, b.x) && Math.min(a.y, b.y) <= p.y && p.y <= Math.max(a.y, b.y)) {
                        return true;
                    }
                } else if (CbGeoUtils.sign(a.y - p.y) <= 0) {
                    if (ccw > 0 && CbGeoUtils.sign(b.y - p.y) > 0) {
                        windingNumber++;
                    }
                } else if (ccw < 0 && CbGeoUtils.sign(b.y - p.y) <= 0) {
                    windingNumber--;
                }
            }
            return windingNumber != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: convertAndScaleLatLng, reason: merged with bridge method [inline-methods] */
        public Point lambda$new$0(LatLng latLng) {
            double x = latLng.lat - this.mOrigin.lat;
            double y = latLng.lng - this.mOrigin.lng;
            if (CbGeoUtils.sign(this.mOrigin.lng) != 0 && CbGeoUtils.sign(this.mOrigin.lng) != CbGeoUtils.sign(latLng.lng)) {
                double distCross0thMeridian = Math.abs(this.mOrigin.lng) + Math.abs(latLng.lng);
                if (CbGeoUtils.sign((2.0d * distCross0thMeridian) - 360.0d) > 0) {
                    y = CbGeoUtils.sign(this.mOrigin.lng) * (360.0d - distCross0thMeridian);
                }
            }
            return new Point(x * SCALE, SCALE * y);
        }

        private static double crossProduct(Point a, Point b) {
            return (a.x * b.y) - (a.y * b.x);
        }

        static final class Point {
            public final double x;
            public final double y;

            Point(double x, double y) {
                this.x = x;
                this.y = y;
            }

            public Point subtract(Point p) {
                return new Point(this.x - p.x, this.y - p.y);
            }
        }

        public String toString() {
            if (TelephonyUtils.IS_DEBUGGABLE) {
                String str = "Polygon: " + this.mVertices;
                return str;
            }
            return "Polygon: ";
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Polygon)) {
                return false;
            }
            Polygon p = (Polygon) o;
            if (this.mVertices.size() != p.mVertices.size()) {
                return false;
            }
            for (int i = 0; i < this.mVertices.size(); i++) {
                if (!this.mVertices.get(i).equals(p.mVertices.get(i))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static class Circle implements Geometry {
        private final LatLng mCenter;
        private final double mRadiusMeter;

        public Circle(LatLng center, double radiusInMeters) {
            this.mCenter = center;
            this.mRadiusMeter = radiusInMeters;
        }

        public LatLng getCenter() {
            return this.mCenter;
        }

        public double getRadius() {
            return this.mRadiusMeter;
        }

        @Override // android.telephony.CbGeoUtils.Geometry
        public boolean contains(LatLng latLng) {
            return this.mCenter.distance(latLng) <= this.mRadiusMeter;
        }

        public String toString() {
            if (TelephonyUtils.IS_DEBUGGABLE) {
                String str = "Circle: " + this.mCenter + ", radius = " + this.mRadiusMeter;
                return str;
            }
            return "Circle: ";
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Circle)) {
                return false;
            }
            Circle c = (Circle) o;
            return this.mCenter.equals(c.mCenter) && Double.compare(this.mRadiusMeter, c.mRadiusMeter) == 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<android.telephony.CbGeoUtils.Geometry> parseGeometriesFromString(java.lang.String r11) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "\\s*;\\s*"
            java.lang.String[] r1 = r11.split(r1)
            int r2 = r1.length
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r2) goto L8e
            r5 = r1[r4]
            java.lang.String r6 = "\\s*\\|\\s*"
            java.lang.String[] r6 = r5.split(r6)
            r7 = r6[r3]
            int r8 = r7.hashCode()
            r9 = 1
            switch(r8) {
                case -1360216880: goto L2e;
                case -397519558: goto L23;
                default: goto L22;
            }
        L22:
            goto L38
        L23:
            java.lang.String r8 = "polygon"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L22
            r7 = r9
            goto L39
        L2e:
            java.lang.String r8 = "circle"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L22
            r7 = r3
            goto L39
        L38:
            r7 = -1
        L39:
            switch(r7) {
                case 0: goto L75;
                case 1: goto L55;
                default: goto L3c;
            }
        L3c:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Invalid geometry format "
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "CbGeoUtils"
            com.android.telephony.Rlog.e(r8, r7)
            goto L8b
        L55:
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r6.length
            int r8 = r8 - r9
            r7.<init>(r8)
            r8 = 1
        L5d:
            int r9 = r6.length
            if (r8 >= r9) goto L6c
            r9 = r6[r8]
            android.telephony.CbGeoUtils$LatLng r9 = parseLatLngFromString(r9)
            r7.add(r9)
            int r8 = r8 + 1
            goto L5d
        L6c:
            android.telephony.CbGeoUtils$Polygon r8 = new android.telephony.CbGeoUtils$Polygon
            r8.<init>(r7)
            r0.add(r8)
            goto L8b
        L75:
            android.telephony.CbGeoUtils$Circle r7 = new android.telephony.CbGeoUtils$Circle
            r8 = r6[r9]
            android.telephony.CbGeoUtils$LatLng r8 = parseLatLngFromString(r8)
            r9 = 2
            r9 = r6[r9]
            double r9 = java.lang.Double.parseDouble(r9)
            r7.<init>(r8, r9)
            r0.add(r7)
        L8b:
            int r4 = r4 + 1
            goto Le
        L8e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.telephony.CbGeoUtils.parseGeometriesFromString(java.lang.String):java.util.List");
    }

    public static String encodeGeometriesToString(List<Geometry> geometries) {
        if (geometries == null || geometries.isEmpty()) {
            return "";
        }
        return (String) geometries.stream().map(new Function() { // from class: android.telephony.CbGeoUtils$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CbGeoUtils.encodeGeometryToString((CbGeoUtils.Geometry) obj);
            }
        }).filter(new Predicate() { // from class: android.telephony.CbGeoUtils$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CbGeoUtils.lambda$encodeGeometriesToString$1((String) obj);
            }
        }).collect(Collectors.joining(NavigationBarInflaterView.GRAVITY_SEPARATOR));
    }

    static /* synthetic */ boolean lambda$encodeGeometriesToString$1(String encodedStr) {
        return !TextUtils.isEmpty(encodedStr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String encodeGeometryToString(Geometry geometry) {
        StringBuilder sb = new StringBuilder();
        if (geometry instanceof Polygon) {
            sb.append(POLYGON_SYMBOL);
            for (LatLng latLng : ((Polygon) geometry).getVertices()) {
                sb.append(NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER);
                sb.append(latLng.lat);
                sb.append(",");
                sb.append(latLng.lng);
            }
        } else if (geometry instanceof Circle) {
            sb.append(CIRCLE_SYMBOL);
            Circle circle = (Circle) geometry;
            sb.append(NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER);
            sb.append(circle.getCenter().lat);
            sb.append(",");
            sb.append(circle.getCenter().lng);
            sb.append(NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER);
            sb.append(circle.getRadius());
        } else {
            com.android.telephony.Rlog.e(TAG, "Unsupported geometry object " + geometry);
            return null;
        }
        return sb.toString();
    }

    public static LatLng parseLatLngFromString(String str) {
        String[] latLng = str.split("\\s*,\\s*");
        return new LatLng(Double.parseDouble(latLng[0]), Double.parseDouble(latLng[1]));
    }

    public static int sign(double value) {
        if (value > 1.0E-7d) {
            return 1;
        }
        return value < -1.0E-7d ? -1 : 0;
    }
}
