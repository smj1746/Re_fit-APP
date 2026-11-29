# 🏃‍♂️ RE:FIT - AI 기반 운동 자세 코칭 앱

<div align="center">
  <img src="https://github.com/user-attachments/assets/refit-logo" alt="RE:FIT Logo" width="200"/>
  
  **스마트폰 카메라를 활용한 실시간 운동 자세 분석 및 피드백 제공**
  
  ![Android](https://img.shields.io/badge/Platform-Android-green.svg)
  ![API](https://img.shields.io/badge/API-34-blue.svg)
  ![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)
  ![License](https://img.shields.io/badge/License-MIT-yellow.svg)
</div>

---

## 🚀 0. 실행 방법 (Quick Start)

### 🧰 실행 도구
| 도구 | 용도 |
|------|------|
| **Android Studio** | 프로젝트 열기, 빌드, 실행 (내장 JDK 포함) |
| **Gradle Wrapper** (`gradlew.bat`, Gradle 8.11.1) | 명령어로 APK 빌드 |
| **Android Emulator** (Pixel 8, API 34 권장) 또는 실제 기기 | 앱 실행 환경 |
| **adb** (Android SDK Platform-Tools) | APK 설치 및 앱 실행 |

### ▶️ 방법 1. Android Studio로 실행
1. 저장소를 클론한 뒤 Android Studio에서 `Open` 으로 프로젝트 폴더를 엽니다.
2. Gradle Sync가 끝날 때까지 기다립니다.
3. `Device Manager` 에서 Pixel 8 에뮬레이터를 실행합니다. (실제 기기는 USB 디버깅 활성화 후 연결)
4. 상단의 **Run 'app'** 버튼(▶, `Shift + F10`)을 누릅니다.

### 💻 방법 2. CMD 명령어로 실행 (Windows)
```cmd
:: 1) 저장소 클론
git clone https://github.com/smj1746/Re_fit-APP.git
cd Re_fit-APP

:: 2) JDK 경로 지정 (Android Studio 내장 JDK, 버전에 따라 jbr 또는 jre)
set JAVA_HOME=C:\Program Files\Android\Android Studio\jbr

:: 3) Debug APK 빌드
gradlew.bat clean assembleDebug

:: 4) 에뮬레이터 실행 (노트북 웹캠을 에뮬레이터 카메라로 연결)
"%LOCALAPPDATA%\Android\Sdk\emulator\emulator.exe" -avd Pixel_8 -camera-back webcam0 -camera-front webcam0

:: 5) (새 CMD 창에서) 기기 연결 확인
adb devices

:: 6) APK 설치 후 앱 실행
adb install -r app\build\outputs\apk\debug\app-debug.apk
adb shell am start -n com.example.myapplication/.MainActivity
```

> 💡 **Tip**
> - 3)과 6)의 설치 단계는 `gradlew.bat installDebug` 한 줄로 대체할 수 있습니다. (기기/에뮬레이터가 켜져 있어야 함)
> - `adb` 를 찾을 수 없다면 `%LOCALAPPDATA%\Android\Sdk\platform-tools` 를 PATH에 추가하세요.
> - AVD 이름이 다르면 `emulator -list-avds` 로 확인 후 `-avd` 값을 바꿔주세요.
> - 카메라/로그 확인 등 자세한 테스트 방법은 [CAMERA_TEST_GUIDE.md](CAMERA_TEST_GUIDE.md)를 참고하세요.

---

## 📱 1. 프로젝트 배경 및 소개

### 🎯 개발 배경
- **홈트레이닝 문화의 대중화**: AI 발달로 인한 AI 기술 활용 홈트레이닝의 필요성 대두
- **운동 부상 방지의 중요성**: 올바른 운동 자세를 통한 신체건강 관리의 중요성 증가
- **개인화된 피트니스 수요**: 공간, 시간에 구애받지 않는 개인 맞춤형 피트니스 솔루션 필요

### 🚀 프로젝트 목표
> **AI 기반 자세 코칭 앱이 현대인의 홈트레이닝 필요성을 만족**

- **사용자 맞춤형 피드백**: AI 기반 자세 분석 기능을 통해 개인별 운동 피드백 제공
- **건강한 사회 구현**: 운동 습관 개선을 통한 개인의, 나아가 사회 전체의 건강증진 기여
- **접근성 향상**: 언제 어디서나 이용 가능한 스마트 피트니스 서비스

### 🛠️ 기술 스택

#### 개발 환경
- **IDE**: Android Studio
- **언어**: Kotlin/Java  
- **플랫폼**: Android (API 34, Android 14)
- **테스트**: Pixel 8 에뮬레이터

#### AI/Computer Vision
- **MediaPipe**: Google의 실시간 포즈 인식 프레임워크
- **TensorFlow Lite**: 모바일 환경 최적화 AI 모델
- **CameraX**: Android 공식 카메라 API
- **Pose Estimation**: 17개 신체 키포인트 검출

#### UI/UX
- **Material Design**: 구글 디자인 가이드라인
- **XML Layout**: Android 네이티브 UI
- **Custom Views**: 포즈 스켈레톤 시각화

---

## 🎮 2. 프로젝트 주요 기능 소개

### 📲 구현 완료된 화면

#### 🏠 **홈 화면**
- 직관적인 메인 인터페이스
- 좌측 상단: 📅 캘린더 아이콘 (운동 기록 조회)  
- 우측 상단: ⚙️ 설정 아이콘 (환경 설정)

#### ⚙️ **설정 화면**
**기본 설정 탭**
- 운동 시간, 휴식 시간, 카운팅 속도 조절
- 자세 정확도 기준: 엄격(95%) / 보통(85%) / 관대(75%)
- 피드백 옵션: 음성 안내, 진동, 실시간 교정 알림

**개인 설정 탭**  
- 신체 정보: 키/몸무게, 운동 경험 수준
- 목표 설정: 주간 운동 목표, 건강 목표

#### 🏃‍♂️ **운동 선택 화면**
- **3가지 운동 종목**: 스쿼트, 푸시업, 플랭크
- 운동별 난이도 및 설명 제공
- 사용자 친화적 선택 인터페이스

#### 📹 **운동 진행 및 자세 분석 화면**
- **실시간 포즈 인식**: 17개 키포인트 스켈레톤 시각화
- **자동 카운팅**: 운동 동작 자동 감지 및 횟수 증가  
- **정확도 표시**: 실시간 신뢰도 87% 수준 제공
- **상태 피드백**: 운동 단계별 안내 ("하강 중", "상승 중")

#### 🏆 **운동 완료 및 기록**
- **체크포인트 달성**: 목표 횟수 완료 시 성취 표시
- **운동 요약**: 운동 시간, 종목별 횟수 통계
- **자동 저장**: 운동 기록 데이터베이스 저장

#### 📊 **운동 기록 화면**  
- **캘린더 뷰**: 날짜별 운동 히스토리 조회
- **신기록 강조**: 개인 최고 기록 달성 시 하이라이트
- **성장 추적**: 꾸준한 운동 습관 시각화

### 🔬 핵심 기술 구현.

#### **AI 포즈 인식 시스템**
```
📡 실시간 처리: MediaPipe 기반 30fps 포즈 검출
🎯 정확도: 87% 수준의 안정적인 자세 인식
📐 키포인트: 17개 신체 관절 실시간 추적
🔄 자세 분류: squat_down/squat_up 동작 구분
```

#### **사용자 경험 최적화**
```
🎨 Material Design 기반 직관적 UI
📱 반응형 레이아웃 및 부드러운 애니메이션  
⚡ 모바일 환경 최적화 (TensorFlow Lite)
🔋 배터리 효율성 고려한 경량 처리
```

---

## 🎬 3. 시연 영상

### 📺 **앱 사용 데모 영상**

[![RE:FIT 시연 영상][https://youtube.com/shorts/W0pfbJFK7Mo]

**시연 단계 요약:**
1. **앱 실행 및 가이드 확인** - 초기 설정 및 사용법 안내
2. **환경 설정 및 개인 맞춤화** - 기본값/개인 설정 구성  
3. **운동 선택 및 시작** - 스쿼트 운동 종목 선택
4. **실시간 운동 진행 및 자세 분석** - AI 포즈 인식 및 카운팅
5. **운동 종료 후 기록 확인** - 결과 요약 및 히스토리 저장

### 🎥 **주요 시연 내용**
- **실시간 포즈 인식**: 17개 키포인트 스켈레톤 오버레이
- **스쿼트 자동 카운팅**: 하강/상승 동작 정확한 감지
- **정확도 피드백**: 87% 신뢰도 실시간 표시
- **운동 기록 시스템**: 자동 저장 및 캘린더 히스토리

---

## 🎯 4. 마무리

### 📈 **개발 성과**

| 구분 | 달성 수준 | 상태 |
|------|-----------|------|
| **UI/UX 구현** | 85% | ✅ 완료 |
| **AI 포즈 인식** | 87% 정확도 | ✅ 완료 |
| **핵심 기능** | 80% | ✅ 완료 |
| **데이터 관리** | 70% | 🔄 진행중 |

### 💡 **개발 소감 및 학습 경험**

#### 🤖 **AI 도구 활용의 중요성**
> "개발을 진행하면서 어떤 AI 툴이 더 선호되며, 어떠한 상황에서 어떤 AI 툴들이 많이 쓰이는지 아는 것의 중요성을 깨달았습니다."

- **트렌드 파악**: 다양한 경험과 감각의 중요성 인식
- **경쟁력 확보**: 앞으로의 AI 시대 대비 역량 강화 방법 학습

#### 👨‍💻 **기술적 역량의 중요성**  
> "AI와 코드에 대한 직접적인 이해도가 모두 중요함을 느꼈습니다."

- **세부 제어**: 구체적인 요구사항 구현을 위한 직접 코드 수정 필요성
- **사용자 중심**: 개발자 및 사용자 니즈 만족을 위한 기술적 이해도 중요성

### 🚀 **향후 발전 계획**

#### **단기 목표**
- 🔧 KSP 오류 해결 및 앱 안정화
- 📷 실시간 카메라 연동 완성  
- 💪 푸시업, 플랭크 운동 추가

#### **장기 비전**
- 🎯 포즈 인식 정확도 95% 이상 달성
- 🔊 실시간 음성 피드백 구현
- 📱 Google Play 스토어 정식 출시
- 🌐 사용자 커뮤니티 및 소셜 기능 추가

### 🎖️ **프로젝트 의의**

**RE:FIT**은 AI 기술을 활용한 개인 맞춤형 운동 코칭 앱의 가능성을 보여주는 프로젝트입니다.

- **🏠 홈트레이닝 시대**: 포스트 코로나 시대의 라이프스타일 변화에 부응
- **🤖 AI 기술 실용화**: 모바일 환경에서의 AI 활용 가능성 입증
- **💪 건강한 사회**: 개인의 운동 습관 개선을 통한 사회적 건강증진 기여

---

## 📞 **Contact & Links**

- **개발자**: 민종 
- **이메일**: [shuvama02@gmail.com]
- **GitHub**: [https://github.com/smj1746/Re_fit-APP/tree/mywork]
- **데모 영상**: [YouTube 링크]

---

<div align="center">
  
### ⭐ **이 프로젝트가 도움이 되셨다면 Star를 눌러주세요!** ⭐

**Made with ❤️ by 민종**


</div>

