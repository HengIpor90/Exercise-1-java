## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).


Exercise one 
📋 ប្រធានលំហាត់៖ Solaris Enterprise Engine (Java OOP & Loops)
ចូរបង្កើតប្រព័ន្ធគ្រប់គ្រងសហគ្រាសមួយ ដោយប្រើប្រាស់ Interface តែមួយទៅបញ្ជាលើក្រុមហ៊ុនទាំង ៥ ដែលមានការងារ និងលក្ខខណ្ឌ Loop ខុសៗគ្នា។
1. Structure Pattern (ទម្រង់ការរៀបចំឯកសារ)
អ្នកត្រូវបង្កើតឯកសារ Java ចំនួន ៧ Files នៅក្នុង Folder តែមួយ៖
EnterpriseAction.java (Interface មេ)
RetailCompany.java (Class ក្រុមហ៊ុនទី ១)
BankEnterprise.java (Class ក្រុមហ៊ុនទី ២)
University.java (Class ក្រុមហ៊ុនទី ៣)
GlobalJobAgency.java (Class ក្រុមហ៊ុនទី ៤)
TravelAgency.java (Class ក្រុមហ៊ុនទី ៥)
Main.java (Class សម្រាប់ Run កម្មវិធីរួម)

2. ការកំណត់ភារកិច្ចលើ Class នីមួយៗ (Detailed Requirements)
🛠️ Interface: EnterpriseAction
មុខងារ៖ កំណត់ Method រួមមួយឈ្មោះថា processTransaction(int limit) (គ្មានកូដ {} ទេ)។ គ្រប់ Class ទាំងអស់ត្រូវតែ implements Interface នេះ។

🏬 Class 1: RetailCompany (ក្រុមហ៊ុនលក់ដូរ)
ភារកិច្ច៖ គ្រប់គ្រងទិន្នន័យវិក្កយបត្រ។
កូដខាងក្នុង៖ ត្រូវប្រើ for loop រត់ចាប់ពីលេខ ១ ដល់ចំនួន limit។
Logic៖ ក្នុងមួយជុំៗ ត្រូវគណនាទឹកប្រាក់លក់សរុប (យកជុំទី i គុណនឹង 120.5) រួច Print បង្ហាញលេខវិក្កយបត្រ និងទឹកប្រាក់នោះលើអេក្រង់។

🏦 Class 2: BankEnterprise (ធនាគារជាតិ)
ភារកិច្ច៖ ពិនិត្យការចេញចូលលុយរបស់អតិថិជន។
កូដខាងក្នុង៖ ត្រូវប្រើ while loop រត់ចាប់ពីលេខ ១ ដល់ចំនួន limit។
Logic៖ ប្រើលក្ខខណ្ឌ if-else ឆែកមើលលេខរៀងជុំ (Count)៖
បើជុំនោះជា លេខគូ៖ Print បង្ហាញថា អតិថិជនធ្វើការ [ដាក់ប្រាក់]។
បើជុំនោះជា លេខសេស៖ Print បង្ហាញថា អតិថិជនធ្វើការ [ដកប្រាក់]។

🎓 Class 3: University (សាកលវិទ្យាល័យ)
ភារកិច្ច៖ ចុះឈ្មោះនិស្សិតថ្មី និងបង្កើតអត្តសញ្ញាណប័ណ្ណស្វ័យប្រវត្ត។
កូដខាងក្នុង៖ ត្រូវប្រើ for loop។
Logic៖ ក្នុងមួយជុំៗ ត្រូវបង្កើត String តំណាងឲ្យ ID និស្សិត (ឧទាហរណ៍៖ STU-2026- ភ្ជាប់ជាមួយលេខជុំ) រួច Print បង្ហាញសារថា និស្សិត ID នោះបានចុះឈ្មោះជោគជ័យ។

🌐 Class 4: GlobalJobAgency (ក្រុមហ៊ុនបរទេស)
ភារកិច្ច៖ សម្ភាសន៍ និងចម្រាញ់បុគ្គលិក។
កូដខាងក្នុង៖ ត្រូវប្រើ for loop។
Logic៖ ប្រើលក្ខខណ្ឌ if-else នៅខាងក្នុង Loop ដើម្បីកំណត់ថា៖
បើជុំនោះចំ លេខ ២៖ បេក្ខជនលទ្ធផល [FAILED] (ធ្លាក់)។
ក្រៅពីលេខ ២៖ បេក្ខជនលទ្ធផល [PASSED] (ជាប់)។

✈️ Class 5: TravelAgency (ក្រុមហ៊ុនទេសចរណ៍)
ភារកិច្ច៖ ដំណើរការកក់កញ្ចប់ដំណើរកម្សាន្ត។
កូដខាងក្នុង៖ ត្រូវប្រើ do-while loop។
Logic៖ ក្នុង block do ត្រូវ Print បង្ហាញលេខកញ្ចប់ទេសចរណ៍ដែលបានកក់សំបុត្ររួចរាល់ រួចកើនតម្លៃ Variable រហូតដល់គ្រប់ចំនួន limit នៅក្នុង while។

💻 Class 6: Main (មជ្ឈមណ្ឌលបញ្ជា)
ភារកិច្ច៖ បង្កើត Object របស់ក្រុមហ៊ុនទាំង ៥ ដោយប្រកាស DataType ជាប្រភេទ Interface (EnterpriseAction)។
Logic៖ ហៅ Method processTransaction() របស់ក្រុមហ៊ុននីមួយៗឲ្យដំណើរការបន្តបន្ទាប់គ្នា ដោយបោះតម្លៃ limit ខុសៗគ្នាទៅតាមចិត្ត (ឧទាហរណ៍៖ ក្រុមហ៊ុនទី១ ឲ្យរត់ 3 ជុំ, ក្រុមហ៊ុនទី២ ឲ្យរត់ 4 ជុំ...)។

3. ទម្រង់លទ្ធផលរំពឹងទុក (Target Output Pattern)
នៅពេលអ្នកសរសេរកូដត្រូវតាមលក្ខខណ្ឌខាងលើទាំងស្រុង ហើយចុច Run លើ Main.java វានឹងចេញលទ្ធផលលំដាប់លំដោយបែបនេះ៖
=================================================
   STARTING SOLARIS ENTERPRISE SINGLE PROCESS    
=================================================

🏬 [ក្រុមហ៊ុនលក់ដូរ] 
-> បង្ហាញលេខវិក្កយបត្រ និងតម្លៃ (រត់តាមចំនួនជុំ For)

🏦 [ធនាគារជាតិ] 
-> បង្ហាញលេខអតិថិជន ឆ្លាស់គ្នា ដាក់ប្រាក់/ដកប្រាក់ (រត់តាម While + If-Else)

🎓 [សាកលវិទ្យាល័យ] 
-> បង្ហាញ ID និស្សិតដែលបានចុះឈ្មោះ (រត់តាម For)

🌐 [ក្រុមហ៊ុនបរទេស] 
-> បង្ហាញលទ្ធផលបេក្ខជន PASSED ឬ FAILED (រត់តាម For + If)

✈️ [ក្រុមហ៊ុនទេសចរណ៍] 
-> បង្ហាញការកក់កញ្ចប់ទេសចរណ៍ (រត់តាម Do-While)

=================================================
      ALL ENTERPRISE PROCESSES COMPLETED         
=================================================