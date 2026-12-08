import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

public class GeneratePresentation {
    private record Slide(String title, List<String> bullets) {}

    private static final String P = "http://schemas.openxmlformats.org/presentationml/2006/main";
    private static final String A = "http://schemas.openxmlformats.org/drawingml/2006/main";
    private static final String R = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
    private static final String PKG = "http://schemas.openxmlformats.org/package/2006/relationships";
    private static final List<Slide> SLIDES = List.of(
        slide("PLAZMO DRIVE", "Sustentación final | 07/12/2026", "Versión Maven declarada: 1.0.0 (etiqueta Git no confirmada)", "Sistema web de usuarios, vehículos, reservas y reportes"),
        slide("Problema y necesidad", "Organizar las operaciones del proyecto en una aplicación web.", "Ofrecer una API REST JSON para las funciones del negocio.", "Conservar una arquitectura sencilla: frontend, servicios y persistencia."),
        slide("Objetivos del proyecto", "Gestionar usuarios y autenticación.", "Administrar vehículos y consultar disponibilidad.", "Crear, consultar y cancelar reservas.", "Proveer indicadores agregados mediante reportes."),
        slide("Tecnologías", "Java 21 y Jakarta EE 10.", "Payara Micro 6.2025.11 y Maven.", "PostgreSQL 16 con JPA/EclipseLink.", "Frontend en HTML, CSS y JavaScript."),
        slide("Arquitectura", "Navegador web: páginas HTML/CSS/JavaScript.", "WAR en Payara Micro: endpoints REST que intercambian JSON.", "JPA/EclipseLink usa el JNDI java:app/jdbc/plazmodrive.", "PostgreSQL 16 almacena los datos; API local documentada en 8081."),
        slide("Módulos funcionales", "Usuarios: listar, consultar, crear, actualizar, eliminar y autenticar.", "Vehículos: CRUD con validación de placa y año.", "Reservas: listar/filtrar, consultar, crear y cancelar.", "Reportes: conteos de usuarios, vehículos disponibles y reservas."),
        slide("Pruebas", "Maven: resultados comunicados por el usuario.", "15 pruebas ejecutadas; 0 fallos, 0 errores y 0 omitidas.", "Cuatro GET HTTP 200 fueron reportados; evidencia adjunta pendiente.", "POST, PUT y DELETE permanecen pendientes."),
        slide("Resultados de calidad", "JaCoCo: 218 de 1.614 instrucciones cubiertas.", "Cobertura de instrucciones: 13,51%; 1.396 no cubiertas.", "18 clases analizadas; cobertura baja, no equivale a cobertura funcional.", "Maven test/verify y empaquetado WAR: BUILD SUCCESS informado."),
        slide("Limitaciones y pendientes", "No se adjuntó evidencia Postman para los GET reportados.", "Operaciones de escritura no validadas en base aislada.", "Dockerfile/Compose preparados; operación no verificada.", "La etiqueta Git de versión no está confirmada."),
        slide("Conclusiones", "La arquitectura y tecnologías acordadas se mantienen.", "Los recursos REST cubren los módulos principales.", "Adjuntar soportes originales de Maven, JaCoCo y Postman.", "Validar escrituras solo en entorno aislado y Docker bajo autorización.")
    );

    private static Slide slide(String title, String... bullets) {
        return new Slide(title, List.of(bullets));
    }

    public static void main(String[] args) throws Exception {
        Path output = Path.of(args[0]);
        try (OutputStream file = java.nio.file.Files.newOutputStream(output);
             ZipOutputStream zip = new ZipOutputStream(file, StandardCharsets.UTF_8)) {
            entry(zip, "[Content_Types].xml", contentTypes());
            entry(zip, "_rels/.rels", rootRels());
            entry(zip, "ppt/presentation.xml", presentation());
            entry(zip, "ppt/_rels/presentation.xml.rels", presentationRels());
            entry(zip, "ppt/slideMasters/slideMaster1.xml", master());
            entry(zip, "ppt/slideMasters/_rels/slideMaster1.xml.rels", masterRels());
            entry(zip, "ppt/slideLayouts/slideLayout1.xml", layout());
            entry(zip, "ppt/slideLayouts/_rels/slideLayout1.xml.rels", layoutRels());
            entry(zip, "ppt/theme/theme1.xml", theme());
            for (int i = 0; i < SLIDES.size(); i++) {
                int n = i + 1;
                entry(zip, "ppt/slides/slide" + n + ".xml", slideXml(SLIDES.get(i)));
                entry(zip, "ppt/slides/_rels/slide" + n + ".xml.rels", slideRels());
            }
        }
        try (ZipFile zip = new ZipFile(output.toFile())) {
            String[] required = {"[Content_Types].xml", "_rels/.rels", "ppt/presentation.xml",
                "ppt/slideMasters/slideMaster1.xml", "ppt/slideLayouts/slideLayout1.xml",
                "ppt/theme/theme1.xml", "ppt/slides/slide1.xml", "ppt/slides/slide10.xml"};
            for (String name : required) {
                if (zip.getEntry(name) == null) throw new IllegalStateException("Missing PPTX part: " + name);
            }
            System.out.println("Created and ZIP-validated " + output + " with " + SLIDES.size() + " slides.");
        }
    }

    private static void entry(ZipOutputStream zip, String name, String content) throws Exception {
        zip.putNextEntry(new ZipEntry(name));
        zip.write(content.getBytes(StandardCharsets.UTF_8));
        zip.closeEntry();
    }

    private static String contentTypes() {
        StringBuilder b = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>")
            .append("<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">")
            .append("<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>")
            .append("<Default Extension=\"xml\" ContentType=\"application/xml\"/>")
            .append("<Override PartName=\"/ppt/presentation.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.presentation.main+xml\"/>")
            .append("<Override PartName=\"/ppt/slideMasters/slideMaster1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.slideMaster+xml\"/>")
            .append("<Override PartName=\"/ppt/slideLayouts/slideLayout1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.slideLayout+xml\"/>")
            .append("<Override PartName=\"/ppt/theme/theme1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.theme+xml\"/>");
        for (int i = 1; i <= SLIDES.size(); i++)
            b.append("<Override PartName=\"/ppt/slides/slide").append(i)
                .append(".xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.slide+xml\"/>");
        return b.append("</Types>").toString();
    }

    private static String rootRels() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"" + PKG
            + "\"><Relationship Id=\"rId1\" Type=\"" + R
            + "/officeDocument\" Target=\"ppt/presentation.xml\"/></Relationships>";
    }

    private static String presentation() {
        StringBuilder b = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>")
            .append("<p:presentation xmlns:a=\"").append(A).append("\" xmlns:r=\"").append(R)
            .append("\" xmlns:p=\"").append(P).append("\"><p:sldMasterIdLst><p:sldMasterId id=\"2147483648\" r:id=\"rId1\"/></p:sldMasterIdLst><p:sldIdLst>");
        for (int i = 1; i <= SLIDES.size(); i++)
            b.append("<p:sldId id=\"").append(255 + i).append("\" r:id=\"rId").append(i + 1).append("\"/>");
        return b.append("</p:sldIdLst><p:sldSz cx=\"12192000\" cy=\"6858000\" type=\"screen16x9\"/><p:notesSz cx=\"6858000\" cy=\"9144000\"/></p:presentation>").toString();
    }

    private static String presentationRels() {
        StringBuilder b = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"")
            .append(PKG).append("\"><Relationship Id=\"rId1\" Type=\"").append(R)
            .append("/slideMaster\" Target=\"slideMasters/slideMaster1.xml\"/>");
        for (int i = 1; i <= SLIDES.size(); i++)
            b.append("<Relationship Id=\"rId").append(i + 1).append("\" Type=\"").append(R)
                .append("/slide\" Target=\"slides/slide").append(i).append(".xml\"/>");
        return b.append("</Relationships>").toString();
    }

    private static String groupTree() {
        return "<p:spTree><p:nvGrpSpPr><p:cNvPr id=\"1\" name=\"\"/><p:cNvGrpSpPr/><p:nvPr/></p:nvGrpSpPr><p:grpSpPr><a:xfrm><a:off x=\"0\" y=\"0\"/><a:ext cx=\"0\" cy=\"0\"/><a:chOff x=\"0\" y=\"0\"/><a:chExt cx=\"0\" cy=\"0\"/></a:xfrm></p:grpSpPr>";
    }

    private static String master() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:sldMaster xmlns:a=\"" + A
            + "\" xmlns:r=\"" + R + "\" xmlns:p=\"" + P + "\"><p:cSld>" + groupTree()
            + "</p:spTree></p:cSld><p:clrMap bg1=\"lt1\" tx1=\"dk1\" bg2=\"lt2\" tx2=\"dk2\" accent1=\"accent1\" accent2=\"accent2\" accent3=\"accent3\" accent4=\"accent4\" accent5=\"accent5\" accent6=\"accent6\" hlink=\"hlink\" folHlink=\"folHlink\"/><p:sldLayoutIdLst><p:sldLayoutId id=\"1\" r:id=\"rId1\"/></p:sldLayoutIdLst><p:txStyles><p:titleStyle/><p:bodyStyle/><p:otherStyle/></p:txStyles></p:sldMaster>";
    }

    private static String masterRels() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"" + PKG
            + "\"><Relationship Id=\"rId1\" Type=\"" + R
            + "/slideLayout\" Target=\"../slideLayouts/slideLayout1.xml\"/><Relationship Id=\"rId2\" Type=\""
            + R + "/theme\" Target=\"../theme/theme1.xml\"/></Relationships>";
    }

    private static String layout() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:sldLayout xmlns:a=\"" + A
            + "\" xmlns:r=\"" + R + "\" xmlns:p=\"" + P
            + "\" type=\"blank\" preserve=\"1\"><p:cSld name=\"Blank\">" + groupTree()
            + "</p:spTree></p:cSld><p:clrMapOvr><a:masterClrMapping/></p:clrMapOvr></p:sldLayout>";
    }

    private static String layoutRels() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"" + PKG
            + "\"><Relationship Id=\"rId1\" Type=\"" + R
            + "/slideMaster\" Target=\"../slideMasters/slideMaster1.xml\"/></Relationships>";
    }

    private static String theme() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><a:theme xmlns:a=\"" + A
            + "\" name=\"PLAZMO DRIVE\"><a:themeElements><a:clrScheme name=\"PD\"><a:dk1><a:sysClr val=\"windowText\" lastClr=\"000000\"/></a:dk1><a:lt1><a:sysClr val=\"window\" lastClr=\"FFFFFF\"/></a:lt1><a:dk2><a:srgbClr val=\"14375B\"/></a:dk2><a:lt2><a:srgbClr val=\"F8FAFC\"/></a:lt2><a:accent1><a:srgbClr val=\"1D70A2\"/></a:accent1><a:accent2><a:srgbClr val=\"3A9D8F\"/></a:accent2><a:accent3><a:srgbClr val=\"E5A93D\"/></a:accent3><a:accent4><a:srgbClr val=\"D96C5F\"/></a:accent4><a:accent5><a:srgbClr val=\"557A95\"/></a:accent5><a:accent6><a:srgbClr val=\"7A6FA8\"/></a:accent6><a:hlink><a:srgbClr val=\"0563C1\"/></a:hlink><a:folHlink><a:srgbClr val=\"954F72\"/></a:folHlink></a:clrScheme><a:fontScheme name=\"Arial\"><a:majorFont><a:latin typeface=\"Arial\"/><a:ea typeface=\"\"/><a:cs typeface=\"\"/></a:majorFont><a:minorFont><a:latin typeface=\"Arial\"/><a:ea typeface=\"\"/><a:cs typeface=\"\"/></a:minorFont></a:fontScheme><a:fmtScheme name=\"Simple\"><a:fillStyleLst><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:fillStyleLst><a:lnStyleLst><a:ln w=\"6350\"><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:ln><a:ln w=\"12700\"><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:ln><a:ln w=\"19050\"><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:ln></a:lnStyleLst><a:effectStyleLst><a:effectStyle><a:effectLst/></a:effectStyle><a:effectStyle><a:effectLst/></a:effectStyle><a:effectStyle><a:effectLst/></a:effectStyle></a:effectStyleLst><a:bgFillStyleLst><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:bgFillStyleLst></a:fmtScheme></a:themeElements></a:theme>";
    }

    private static String slideRels() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"" + PKG
            + "\"><Relationship Id=\"rId1\" Type=\"" + R
            + "/slideLayout\" Target=\"../slideLayouts/slideLayout1.xml\"/></Relationships>";
    }

    private static String slideXml(Slide slide) {
        StringBuilder b = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:sld xmlns:a=\"")
            .append(A).append("\" xmlns:r=\"").append(R).append("\" xmlns:p=\"").append(P)
            .append("\"><p:cSld><p:bg><p:bgPr><a:solidFill><a:srgbClr val=\"F8FAFC\"/></a:solidFill><a:effectLst/></p:bgPr></p:bg>")
            .append(groupTree())
            .append(shape(2, "Slide title", 650000, 320000, 10800000, 750000, paragraph(slide.title(), true)));
        StringBuilder paragraphs = new StringBuilder();
        for (String bullet : slide.bullets()) paragraphs.append(paragraph(bullet, false));
        b.append(shape(3, "Slide content", 850000, 1350000, 10500000, 4700000, paragraphs.toString()))
            .append("</p:spTree></p:cSld><p:clrMapOvr><a:masterClrMapping/></p:clrMapOvr></p:sld>");
        return b.toString();
    }

    private static String shape(int id, String name, long x, long y, long cx, long cy, String text) {
        return "<p:sp><p:nvSpPr><p:cNvPr id=\"" + id + "\" name=\"" + xml(name)
            + "\"/><p:cNvSpPr txBox=\"1\"/><p:nvPr/></p:nvSpPr><p:spPr><a:xfrm><a:off x=\"" + x
            + "\" y=\"" + y + "\"/><a:ext cx=\"" + cx + "\" cy=\"" + cy
            + "\"/></a:xfrm><a:prstGeom prst=\"rect\"><a:avLst/></a:prstGeom><a:noFill/><a:ln><a:noFill/></a:ln></p:spPr><p:txBody><a:bodyPr wrap=\"square\" anchor=\"t\"/><a:lstStyle/>"
            + text + "</p:txBody></p:sp>";
    }

    private static String paragraph(String text, boolean title) {
        int size = title ? 3400 : 2200;
        String color = title ? "14375B" : "202C3A";
        String bullet = title ? "" : "<a:pPr marL=\"304800\" indent=\"-304800\"><a:buChar char=\"•\"/></a:pPr>";
        String bold = title ? " b=\"1\"" : "";
        return "<a:p>" + bullet + "<a:r><a:rPr lang=\"es-CO\" sz=\"" + size + "\"" + bold
            + " dirty=\"0\"><a:solidFill><a:srgbClr val=\"" + color
            + "\"/></a:solidFill><a:latin typeface=\"Arial\"/></a:rPr><a:t>" + xml(text)
            + "</a:t></a:r><a:endParaRPr lang=\"es-CO\" sz=\"" + size + "\"/></a:p>";
    }

    private static String xml(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
            .replace("\"", "&quot;").replace("'", "&apos;");
    }
}
