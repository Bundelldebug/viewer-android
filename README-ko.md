<div align="center">

<img src="docs/images/icon.png" width="96" alt="뷰어 아이콘">

# 뷰어 (Viewer)

**리퀴드 글래스 기반 Android 문서 · 이미지 · PDF 통합 뷰어**

Java · Android 8.0+ · AGSL Liquid Glass · PDFBox · Tesseract OCR

[![최신 버전](https://img.shields.io/github/v/release/Bundelldebug/viewer-android?label=%EC%B5%9C%EC%8B%A0%20%EB%B2%84%EC%A0%84)](https://github.com/Bundelldebug/viewer-android/releases/latest)
[![다운로드 수](https://img.shields.io/github/downloads/Bundelldebug/viewer-android/total?label=%EB%8B%A4%EC%9A%B4%EB%A1%9C%EB%93%9C)](https://github.com/Bundelldebug/viewer-android/releases)
[![라이선스](https://img.shields.io/github/license/Bundelldebug/viewer-android?label=%EB%9D%BC%EC%9D%B4%EC%84%A0%EC%8A%A4)](LICENSE)

[**APK 다운로드**](https://github.com/Bundelldebug/viewer-android/releases/latest) · [모든 릴리스](https://github.com/Bundelldebug/viewer-android/releases) · [English](README.md)

<table>
<tr>
<td width="30%"><img src="docs/images/preview-home-phone.png" alt="뷰어 모바일 홈 화면"></td>
<td width="70%"><img src="docs/images/preview-home-fold.png" alt="뷰어 폴더블 분할 화면"></td>
</tr>
</table>

</div>

> 위 이미지는 Robolectric UI 테스트(`ViewerUiTest`)에서 샘플 파일(`Aurora_Art`, `Viewer_Guide.pdf`)로 렌더링한 캡처입니다. 테스트 환경 특성상 PDF 본문 비트맵은 비어 있으며, 실기기 테스트는 진행하지 못했습니다.

## 차례

[주요 기능](#주요-기능) · [설치](#설치) · [개인정보와 네트워크](#개인정보와-네트워크) · [알려진 제한](#알려진-제한) · [빌드](#빌드)

## 주요 기능

### 홈 · 공유됨 · 둘러보기

<table>
<tr>
<td width="33%"><img src="docs/images/preview-home-phone.png" alt="최근 항목 화면"></td>
<td width="33%"><img src="docs/images/preview-shared-phone.png" alt="공유됨 받은함"></td>
<td width="33%"><img src="docs/images/preview-home-fold.png" alt="폴더블 펼침 화면"></td>
</tr>
<tr>
<td align="center">최근 항목</td>
<td align="center">공유됨 받은함</td>
<td align="center">폴더블 펼침 배치</td>
</tr>
</table>

- **새로운 문서**, **문서 스캔** 글래스 버튼과 최근 항목 카드(격자/목록 전환, 검색, 더보기)를 제공합니다.
- **공유됨** 탭에서 다른 앱의 '공유' 또는 '열기'로 전달된 파일을 한곳에 모아 관리합니다.
- 바형 스마트폰(하단 플로팅 탭 알약), 폴더블 펼침(우측 세로 레일), 태블릿(좌측 사이드바)에 맞춰 자동 배치됩니다.

### PDF · 이미지 · 리치 문서 · 마크업

<table>
<tr>
<td width="33%"><img src="docs/images/preview-pdf-phone.png" alt="PDF 뷰어 툴바"></td>
<td width="33%"><img src="docs/images/preview-image-markup-phone.png" alt="이미지 마크업 도구"></td>
<td width="33%"><img src="docs/images/hwpx-rich-rendered.png" alt="HWPX 리치 문서 렌더링"></td>
</tr>
<tr>
<td align="center">PDF 툴바 및 사이드바</td>
<td align="center">마크업 팔레트</td>
<td align="center">HWP / HWPX 리치 렌더링</td>
</tr>
</table>

- **이미지 편집·마크업**: 초대형 이미지 타일링, 자르기/회전/색 보정, 실행 취소/다시 실행, 펜·형광펜·도형·텍스트·가리기·서명 지원.
- **PDF 뷰어**: 단면/연속/양면 보기, 썸네일 사이드바, 페이지 삽입·삭제·회전·순서 변경, 암호 PDF 해제, 텍스트 검색 및 내보내기.
- **문서·미디어 보기**: HWP / HWPX 리치 서식(표 병합, 음영, 이미지, 글상자), DOCX/XLSX/PPTX/CSV/TXT/Markdown, 내장 오디오/비디오 플레이어.
- **OCR 및 인쇄**: Tesseract 5.5.1(`eng`/`kor`) 내장 및 Android 다중 페이지 인쇄 어댑터 지원.

### 외관과 테마

<img src="docs/images/phone-settings-g-dark.png" width="320" alt="다크 모드 및 스타일 설정">

- **A 스타일**(AGSL 리퀴드 글래스 굴절 효과)과 **G 스타일**(플랫 카드/알약), 강조 색상 8종(시스템 다이나믹 컬러 포함), 글래스 투명도, 라이트/다크 모드를 지원합니다.

## 설치

**요구 사양:** Android 8.0 (API 26) 이상

1. [최신 릴리스](https://github.com/Bundelldebug/viewer-android/releases/latest)에서 `Viewer_Android.apk`를 다운로드하여 설치합니다(또는 **스테이트** 앱에서 바로 업데이트).
2. 출처를 알 수 없는 앱 설치 허용 안내가 나오면 허용합니다.

> **자체 서명 APK입니다.** Play 프로텍트 확인 창이 뜰 수 있습니다. 앱 내 업데이터는 GitHub Releases HTTPS URL(`Bundelldebug/viewer-android`)과 기존 서명 인증서 SHA-256 일치 여부를 검증한 뒤 설치기를 엽니다.

## 개인정보와 네트워크

문서, 최근 기록, 백업, 설정은 기기 내부에만 저장되며 분석/수집 서버를 두지 않습니다.

- **업데이트 확인:** GitHub Releases API (`Bundelldebug/viewer-android`) HTTPS 통신만 사용합니다.
- 리치 문서 WebView는 로컬 파일 접근 및 외부 네트워크 요청을 차단하고(`about:blank` + CSP) 격리 렌더링합니다.

## 알려진 제한

- Windows 환경에서 `aapt2`/`d8` 빌드와 Robolectric 프레임워크 테스트는 통과했으나 **실기기(카메라 스캔, OEM 파일 선택기, 앱 간 드롭, PDF 실렌더링, OCR 실행, 인쇄 서비스)에서는 확인하지 못했습니다.**
- 버그나 개선 의견은 [Issues](https://github.com/Bundelldebug/viewer-android/issues)에 Android 버전과 재현 절차를 함께 남겨 주세요.

## 빌드

JDK 21과 Android SDK Build-Tools 35(`aapt2`, `d8`, `zipalign`, `apksigner`)가 필요합니다. [`vendor/`](vendor/) 체크섬을 자동 검증합니다.

```powershell
powershell -ExecutionPolicy Bypass -File build.ps1
```

빌드 완료 후 `dist/Viewer_Android.apk`가 생성됩니다.

## 라이선스

[MIT License](LICENSE)

삼성전자(Samsung Electronics) 또는 Apple Inc.와 무관한 개인 오픈소스 프로젝트입니다. 언급된 파일 형식 및 상표는 각 소유자의 자산입니다.
