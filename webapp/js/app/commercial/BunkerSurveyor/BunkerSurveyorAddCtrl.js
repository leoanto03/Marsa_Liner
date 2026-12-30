/**
 * 
 *//**
 * 
 */'use strict';

app.controller('BunkerSurveyorAddctrl', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
 
    
    $scope.cancel = function() {
        $state.go('app.commercial.bunkerSurveyor.list');
    };

    $scope.reset=function(){
        $scope.bunker=[];
       
    }

    
    $scope.isEdit = false;
    $scope.bunker = {
            type:'',
            surveyorDate:'',
            voyage:'',
            vessel:'',
            port : '',
            bunkerconfNumber : '',
            surveyor : '',
            surveyFee : '',
            id:'',
            remarks :'',
            quantity:0.0,
            sfoquantity:0.0,
            sgoquantity:0.0,
            inv : '',
            files : []
       //     bunkerCode : ''
         

        }
    

 
    //$scope.getDropDownList();
    
    $scope.save = function(TenderCalenderForm,tenderCalendar) {
     
             if (!($scope.files.length == 0)) {
            if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
          
            
            var SaveData = $scope.bunker;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/bunkerSurveyor/add';
            $http({
                url : myURL,
                data : SaveData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                debugger;
                if(data.success==true){
                  
        /*    if ($scope.files.length > 0) {

                      angular.forEach($scope.files, function(files, index) {
                          var frmData = new FormData();
                          frmData.append("file", files);
                          frmData.append("dbCode", data.dbCode);
                          $.ajax({
                              type : "POST",
                              url : "app/databank/saveuploadfile",
                              data : frmData,
                              contentType : false,
                              processData : false,
                              success : function(result) {
                                  logger.logSuccess("Created successfully!");
                                  $location.path("/pricing/databank/databanklist");
                              }
                          });
                      });

                 }*/
                    if ($scope.files.length > 0) {
                        for (var i=0; i <$scope.files.length ;i++ ){
                            angular.forEach($scope.files[i], function(files, index) {
                             var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("surveyorNo", data.bunkerCode);
                            $.ajax({
                                type : "POST",
                                url : "app/bunkerSurveyor/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });
                        }

                    }
               logger.logSuccess(" Added Successfully");
               $location.path("/bunkerSurveyor/list");
               
              }
              else{
                  if (data.message != null && data.message!='') {
                      logger.logError(data.message);                    
                  } else {
                      logger.logError("Error in Save");
                  }
              }
            }).error(function(data) {
                logger.logError("Unable to Save");
            });
        
        
        }else{
            
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       
        }
        } else {
			logger.logError("File Upload is Required");
		}       
    };
/*    
    $scope.getDropdownvalue = function() {


       // $scope.getDropdownvalue();
    }

    $scope.getDropdownvalue();*/
    
    if($('#form_code_id').val()==undefined || $('#form_code_id').val()=='' || $('#form_code_id').val() ==null){
        $('#form_code_id').val("F3609")
    }


    

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    $scope.bunker.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.bunker.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.bunker.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                quotation : ''
            });

        }

    }
    $scope.$watch('bunker.voyage', function(newValue, oldValue) {
        if (newValue != null && newValue != '' && newValue != undefined) {
            // if('bunker.type=="Bunker Quantity Survey"'){
            $http.get('app/bunkerSurveyor/getbunkerno?voyage='+$scope.bunker.voyage).success(function(datas) {
                $scope.bunkerList = datas.lCommonUtilityBean;
            }).error(function(data) {

            });
          
        }
   });
   $scope.getDropdownvalue = function() {

       if('bunker.type==="Bunker ROB Survey"'){
       $scope.defaultvoyageList = [];
       $scope.bunker.vessel = ''
       $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
           $scope.vesselList = datas.lPortTariffBean;
           $scope.defaultvesselList = datas.lPortTariffBean;
       }).error(function(data) {

       });
       }
       if('bunker.type==="Bunker ROB Survey"'){
           $scope.bunker.voyage = ''
       $scope.$watch('bunker.vessel', function(newValue, oldValue) {
           var tempvoyagelist = [];
           
           if (newValue != '' && newValue != undefined) {

               $http.get('app/bunkerSurveyor/voyageList?vesselCode='+newValue).success(function(datas) {
                   $scope.voyageList = datas;
               }).error(function(data) {

               });

               $scope.voyage = '';
           } else {

               $scope.voyageList = [];
               $scope.voyage = '';
               $scope.bunker.voyage = ''
            //   $scope.porttariff.port = '';
             //  $scope.port = '';
          //     $scope.portList = [];
           }
       });
       }
       $scope.surveyorTypeList = [ {"id" : "Bunker Quantity Survey","text" : "Bunker Quantity Survey"},
                                   {"id" : "Bunker ROB Survey","text" : "Bunker ROB Survey"},
                                   {"id" : "On-Hire/Off-Hire Survey","text" : "On-Hire/Off-Hire Survey"},
                                   {"id" : "Others","text" : "Others"}
                                  ];

       $http.get('app/bunkerSurveyor/getsurveyorlist').success(function(datas) {
           $scope.supplierList = datas.lCommonUtilityBean;
           console.log("$scope.supplierList::::::::::::::::::::");
           console.log($scope.supplierList);
           }).error(function(datas) {
       });
      $scope.$watch('bunker.surveyor', function(newValue, oldValue) {
           var tempvoyagelist = [];
           if ($scope.bunker.surveyor != '' && $scope.bunker.surveyor != undefined && $scope.bunker.type != '' && $scope.bunker.type != undefined) {
               
               $http.get('app/bunkerSurveyor/getsurveyorfee?surveyor='+$scope.bunker.surveyor +'&type='+$scope.bunker.type).success(function(datas) {
                 //  $scope.FeeList = datas.lCommonUtilityBean;
                   $scope.rowCollection = datas.lCommonUtilityBean;
                   var size=datas.lCommonUtilityBean.length-1;
                 //  alert($scope.rowCollection[size].charter_To_Period)
                 //  $scope.ch.fromDate=$scope.rowCollection[size].charter_To_Period
                   $scope.bunker.surveyFee =$scope.rowCollection[size].id;
                   $scope.bunker.currencyCode=$scope.rowCollection[size].currencyCode;

             }).error(function(data) {

               });

          } else {

               $scope.voyageList = [];
               $scope.voyage = '';
    
           }
       });

      $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
          $scope.currencyList = datas;
          }).error(function(datas) {
      });
      
      
               $scope.$watch('bunker.type==="Bunker ROB Survey"', function(newValue, oldValue) {
                   $scope.bunker.vessel = '';
                   $scope.bunker.port = '';
                   $scope.bunker.surveyorDate = '';
                   $scope.bunker.surveyor = '';
                   $scope.bunker.surveyFee = ''; 
               });
               $scope.$watch('bunker.type==="On-Hire/Off-Hire Survey"', function(newValue, oldValue) {
                   $scope.bunker.vessel = '';
                   $scope.bunker.port = '';
                   $scope.bunker.surveyorDate = '' 
                   $scope.bunker.surveyor = '';
                   $scope.bunker.surveyFee = ''; 
               });
               $scope.$watch('bunker.type==="Others"', function(newValue, oldValue) {
                   $scope.bunker.vessel = '';
                   $scope.bunker.port = '';
                   $scope.bunker.surveyorDate = '';
                   $scope.bunker.surveyor = '';
                   $scope.bunker.surveyFee = ''; 
               });
               $scope.$watch('bunker.type==="Bunker Quantity Survey"', function(newValue, oldValue) {
                   $scope.bunker.bunkerconfNumber = '';
                 
               });

               $rootScope.uploadFile = function(element) {
                   $scope.excelfile = element.files[0];
               }
               $scope.files = [];
               $scope.bunker.files = [];
               $scope.adduploadfiles = function() {
                   var obj = []

                   if ($scope.checkundefined($scope.excelfile)) {
                       logger.logError("Please select the file");
                   } else {
                       obj = $filter('filter')($scope.bunker.files, {
                           filename : $scope.excelfile.name
                       }, true);
                   }

                   if (obj != undefined && obj.length > 0) {
                       logger.logError($scope.excelfile.name + " same file already added");
                   } else {
                       $scope.files.push($scope.excelfile);
                       $scope.bunker.files.push({
                           filename : $scope.excelfile.name,
                           filepath : '',
                           quotation : ''
                       });

                   }

               }

               $scope.downloadNewFile = function(id) {
                   $("#tbnewExport" + id).bind('click', function() {
                       // alert('clicked');

                   });
                   $("#tbnewExport" + id).simulateClick('click');
               }
               $.fn.simulateClick = function() {
                   return this.each(function() {
                       if ('createEvent' in document) {
                           var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                           evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                           this.dispatchEvent(evt);
                       } else {
                           this.click(); // IE
                       }
                   });
               }
               $scope.deleteuploadfiles = function(filename) {
                   $scope.tempfiles = [];
                   $scope.tempfilename = [];
                   angular.forEach($scope.files, function(row, index) {
                       if (filename != row.name) {
                           $scope.tempfiles.push(row);
                       }

                   });

                   angular.forEach($scope.bunker.files, function(row, index) {
                       if (filename != row.filename) {
                           $scope.tempfilename.push(row);
                       }

                   });
                   $scope.files = $scope.tempfiles;
                   $scope.bunker.files = $scope.tempfilename;

               }
               $scope.checkundefined = function(value) {
                   var invalid = false;
                   if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
                       invalid = true;
                   }
                   return invalid;

               }
       $scope.$watch('bunker.bunkerconfNumber', function(newValue, oldValue) {
           var tempvoyagelist = [];
           if (newValue != '' && newValue != undefined) {

               $http.get('app/bunkerSurveyor/fetchDetails?bunkerconfNumber='+newValue).success(function(datas) {
                   /*$scope.bunker.voyage = datas.bunkerSurveyorBean.voyage;
                   $scope.bunker.vessel = datas.bunkerSurveyorBean.vessel;*/
                   $scope.bunker.surveyorDate = datas.bunkerSurveyorBean.surveyorDate;
                   $scope.bunker.quantity = datas.bunkerSurveyorBean.quantity;
                   $scope.bunker.port = datas.bunkerSurveyorBean.port;

               }).error(function(data) {

               });

            //   $scope.voyage = '';
           } else {

               /*$scope.voyageList = [];
               $scope.voyage = '';*/
          //     $scope.bunker.voyage = ''
            //   $scope.porttariff.port = '';
             //  $scope.port = '';
          //     $scope.portList = [];
           }
       });
      } 
 
       $scope.$watch('bunker.voyage', function(newValue, oldValue) {
           if(newValue!=undefined && newValue!=null && newValue!=''){
               $http.post('app/commonUtility/getPortwithoutseqByVoyage?voyageId='+newValue).success(function(datas) {
                  // $scope.polList = datas.portList;
                   $scope.podList = datas.portList;
               }); 
           }
       })
       
       
         $http.get('app/commonUtility/getPortList').success(function(datas) {
             $scope.polList = datas;
    })
 
       
       /// currency ----------------------------------
         $scope.$watch('bunker.currencyCode', function(newValue, oldValue) {
           if(newValue!=undefined && newValue!=null && newValue!=''){
               $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                   $scope.exchangeRate = data.exchangeRate;
                   $scope.tcToBcAmtCalculation($scope.bunker.rate);
               }); 
           }
       })     
       $scope.tcToBcAmtCalculation= function(tcAmount){
           debugger;
           if(tcAmount!=undefined && tcAmount!=0 && tcAmount!=''){
               if($scope.exchangeRate!=undefined 
                       && $scope.exchangeRate!=0 && $scope.exchangeRate!=""){
                   var bcAmt = Number((parseFloat(tcAmount) / $scope.exchangeRate));
                   $scope.bunker.surveyFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               }else{
                   $scope.exchangeRate=1;
                   var bcAmt = Number((parseFloat(tcAmount) / $scope.exchangeRate));
                   $scope.bunker.surveyFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               }
           }
         
       }
       $scope.checkIsNaN = function(value){
           if(isNaN(value))
               value = 0
               
           return value;
       }  
       
       
   // };
    
    $scope.getDropdownvalue ();
  
     
    var dropzone = false; //is dropzone used? True or false. Default - false. True if used.
    var total_bytes_uploaded = 0;
    var limit_size = 512000;  // 500 KB * 1024 byte/KB = 512000 bytes.



    // DROP ZONE
    function handleFileSelect2(evt) {
        //total_bytes_uploaded = 0;
        evt.stopPropagation();
        evt.preventDefault();
        dropzone = true;
        handleFileSelect3(evt, dropzone);
        dropzone = false;
    }

    function handleDragOver(evt) {
        evt.stopPropagation();
        evt.preventDefault();
        evt.dataTransfer.dropEffect = 'copy'; // Explicitly show this is a copy.
    }

    // Setup the Drag n' Drop listeners.
//    var dropZone = document.getElementById('drop_zone');
//    dropZone.addEventListener('dragover', handleDragOver, false);
//    dropZone.addEventListener('drop', handleFileSelect2, false);
    
    var dropZone = document.getElementById('drop_zone');
    if(dropZone){
        dropZone.addEventListener('dragover', handleDragOver, false);
        dropZone.addEventListener('drop', handleFileSelect2, false); 
    }





    // PROGRESS BAR
    var reader;
    var progress = document.querySelector('.percent');

    function updateProgress(evt) {
        // evt is a ProgressEvent.
        if (evt.lengthComputable) {
            var percentLoaded = Math.round((evt.loaded / evt.total) * 100);
            // Increase the progress bar length.
            if (percentLoaded < 100) {
                progress.style.width = percentLoaded + '%';
                progress.textContent = percentLoaded + '%';
            }
        }
    }

    function abortRead() {
        reader.abort();
    }

    function errorHandler(evt) {
        switch (evt.target.error.code) {
            case evt.target.error.NOT_FOUND_ERR:
                alert('File Not Found!');
                break;
            case evt.target.error.NOT_READABLE_ERR:
                alert('File is not readable');
                break;
            case evt.target.error.ABORT_ERR:
                break; // noop
            default:
                alert('An error occurred reading this file.');
        }
    }

    function handleFileSelect3(evt, dropzone) {
        debugger;
        total_bytes_uploaded = 0;   //reset total bytes counting
        if(dropzone==true){
            var dropbox_files = evt.dataTransfer.files; //evt.dataTransfer.files not available inside reader.onload, so store this here.
        }
        // Reset progress indicator on new file selection.
        progress.style.width = '0%';
        progress.textContent = '0%';
        reader = new FileReader();
        reader.onerror = errorHandler;
        reader.onprogress = updateProgress;
        reader.onabort = function (e) {
            alert('File read cancelled');
        };
        reader.onloadstart = function (e) {
            document.getElementById('progress_bar').className = 'loading';
        };
        reader.onload = function (e) {
            // Ensure that the progress bar displays 100% at the end.
            progress.style.width = '100%';
            progress.textContent = '100%';
            setTimeout("document.getElementById('progress_bar').className='';", 2000);
            
            //fill result file-list for 3-rd example
            //___BEGIN___
            var files = (dropzone==true)? dropbox_files : evt.target.files; // FileList object
            
            // files is a FileList of File objects. List some properties.
            var output = [];
            for (var i = 0, f; f = files[i]; i++) {
                total_bytes_uploaded = total_bytes_uploaded+f.size;
                output.push('<li><strong>', escape(f.name), '</strong> (', f.type || 'n/a', ') - ',
                f.size, ' bytes, last modified: ',
                f.lastModifiedDate ? f.lastModifiedDate.toLocaleDateString() : 'n/a',
                    '</li>');
            }
            debugger;
            if(files.length >0){
            $scope.files.push(files);
            }
            
            //filelist generated...
            
            if(total_bytes_uploaded>limit_size){
                //add oversize notification...
                output.push('<li><strong><font color="red">total_size (',total_bytes_uploaded,' bytes) > limit_size (',limit_size,' bytes)</font></string></li>');
            }
            document.getElementById('file_list3').innerHTML = '<ul>' + output.join('') + '</ul>';
            //___END___
        };
        
        // Read in the file as a binary string.
        if(dropzone!=true && typeof evt.target.files[0] == 'undefined'){}//if not dropzone, but no any files, maybe selected empty file... Do nothing in this case...
        else{//else, try to read
            reader.readAsBinaryString(
                (dropzone==true)                    //if files uploaded using dropzone
                    ?   evt.dataTransfer.files[0]   //read this
                    :   evt.target.files[0]         //if by selecting files - read this.
            );
        }
    }

//    document.getElementById('files1').addEventListener('change', handleFileSelect3, false);
    var dropZone1 = document.getElementById('files1');
    if(dropZone1){
        addEventListener('change', handleFileSelect3, false);
    } 

});

app.controller('bunkerSurveyorEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {
    //CKEDITOR.loadFullCoreTimeout = 5;

    var path = $location.path();
    var splitPath = path.split("/");
    var bunkerCode = splitPath[splitPath.length - 1];

    $scope.bunker = {
            type:'',
            surveyDate:'',
            voyage:'',
            vessel:'',
            port : '',
            bunkerconfNumber : '',
            surveyor : '',
            surveyFee : '',
            inv:'',
            files : [],
            files1 : []
       //     bunkerCode : ''
         

        }
    if($('#form_code_id').val()==undefined || $('#form_code_id').val()=='' || $('#form_code_id').val() ==null){
        $('#form_code_id').val("F3609")
    }
   $scope.getDropdownvalue = function() {
       
       $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
           $scope.currencyList = datas;
           }).error(function(datas) {
       });
       
       
       
       
       $scope.surveyorTypeList = [ {"id" : "Bunker Quantity Survey","text" : "Bunker Quantity Survey"},
                                   {"id" : "Bunker ROB Survey","text" : "Bunker ROB Survey"},
                                   {"id" : "On-Hire/Off-Hire Survey","text" : "On-Hire/Off-Hire Survey"},
                                   {"id" : "Others","text" : "Others"}
                                  ];


       $http.get('app/bunkerSurveyor/getsurveyorlist').success(function(datas) {
           $scope.supplierList = datas;
           console.log("$scope.supplierList::::::::::::::::::::");
           console.log($scope.supplierList);
           }).error(function(datas) {
       });

       
       if('bunker.type=="Bunker Quantity Survey"'){
           $http.get('app/bunkerSurveyor/getbunkerno').success(function(datas) {
               $scope.bunkerList = datas.lCommonUtilityBean;
           }).error(function(data) {

           });
          
           $scope.$watch('bunker.bunkerconfNumber', function(newValue, oldValue) {
               var tempvoyagelist = [];
               if (newValue != '' && newValue != undefined && !isEdit) {

                   $http.get('app/bunkerSurveyor/fetchDetails?bunkerconfNumber='+newValue).success(function(datas) {
                       /*$scope.bunker.voyage = datas.bunkerSurveyorBean.voyage;
                       $scope.bunker.vessel = datas.bunkerSurveyorBean.vessel;*/
                       $scope.bunker.surveyorDate = datas.bunkerSurveyorBean.surveyorDate;
                       $scope.bunker.quantity = datas.bunkerSurveyorBean.quantity;
                       $scope.bunker.port = datas.bunkerSurveyorBean.port;

                   }).error(function(data) {

                   });

                //   $scope.voyage = '';
               } else {

                   /*$scope.voyageList = [];
                   $scope.voyage = '';*/
              //     $scope.bunker.voyage = ''
                //   $scope.porttariff.port = '';
                 //  $scope.port = '';
              //     $scope.portList = [];
               }
           });
          } 
           $http.get('app/distance/getPort').success(function(datas) {
               console.log(datas.portList);
               $scope.polList = datas.portList;
               $scope.podList = datas.portList;
           });
           $scope.defaultvoyageList = [];
           $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
               $scope.vesselList = datas.lPortTariffBean;
               $scope.defaultvesselList = datas.lPortTariffBean;
           }).error(function(data) {

           });
           $scope.$watch('bunker.vessel', function(newValue, oldValue) {
               var tempvoyagelist = [];
               if (newValue != '' && newValue != undefined) {

                   $http.get('app/bunkerSurveyor/voyageList?vesselCode='+newValue).success(function(datas) {
                       $scope.voyageList = datas;
                   }).error(function(data) {

                   });

                   $scope.voyage = '';
               } else {

                   $scope.voyageList = [];
                   $scope.voyage = '';
                   $scope.bunker.voyage = ''
                //   $scope.porttariff.port = '';
                 //  $scope.port = '';
              //     $scope.portList = [];
               }
           });
     
      
        
       
    };
    
    $scope.getDropdownvalue ();
    

    /// currency ----------------------------------
      $scope.$watch('bunker.currencyCode', function(newValue, oldValue) {
        if(newValue!=undefined && newValue!=null && newValue!=''){
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                $scope.exchangeRate = data.exchangeRate;
            }); 
        }
    })     
    $scope.tcToBcAmtCalculation= function(tcAmount){
        debugger;
        if(tcAmount!=undefined && tcAmount!=0 && tcAmount!=''){
            if($scope.exchangeRate!=undefined 
                    && $scope.exchangeRate!=0 && $scope.exchangeRate!=""){
                var bcAmt = Number((parseFloat(tcAmount) / $scope.exchangeRate));
                $scope.bunker.surveyFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }else{
                $scope.exchangeRate=1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.exchangeRate));
                $scope.bunker.surveyFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }
      
    }
    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0
            
        return value;
    }  
    
    
    
    
    
    
    
    
    $scope.cancel = function() {
        $state.go('app.commercial.bunkerSurveyor.list');
    };

    $scope.isEdit = true;
   
        var url = 'app/bunkerSurveyor/edit?bunkerCode=' + bunkerCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("EDIT data"); 
             
                console.log(data);

                $scope.bunker   =  data.bunkerSurveyorBean;
                $scope.bunker.files   =  data.files;
                $scope.bunker.files1   = [];


              //  $scope.databank.isEdit = data.isEdit;                
            }
             
        });
  
       
        $rootScope.uploadFile = function(element) {
            $scope.excelfile = element.files[0];
        }
        $scope.files = [];
        $scope.bunker.files = [];
        $scope.adduploadfiles = function() {
            var obj = []

            if ($scope.checkundefined($scope.excelfile)) {
                logger.logError("Please select the file");
            } else {
                obj = $filter('filter')($scope.bunker.files, {
                    filename : $scope.excelfile.name
                }, true);
            }

            if (obj != undefined && obj.length > 0) {
                logger.logError($scope.excelfile.name + " same file already added");
            } else {
                $scope.files.push($scope.excelfile);
                $scope.bunker.files.push({
                    filename : $scope.excelfile.name,
                    filepath : '',
                    quotation : ''
                });

            }

        }

        $scope.downloadNewFile = function(id) {
            $("#tbnewExport" + id).bind('click', function() {
                // alert('clicked');

            });
            $("#tbnewExport" + id).simulateClick('click');
        }
        $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click(); // IE
                }
            });
        }
        $scope.checkundefined = function(value) {
            var invalid = false;
            if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
                invalid = true;
            }
            return invalid;

        }

        $scope.deleteuploadfiles = function(filename) {
            $scope.tempfiles = [];
            $scope.tempfilename = [];
            $scope.deletetempfilename = [];
            angular.forEach($scope.files, function(row, index) {
                if (filename != row.name) {
                    $scope.tempfiles.push(row);
                }

            });

            angular.forEach($scope.bunker.files, function(row, index) {
                if (filename != row.filename) {
                    $scope.tempfilename.push(row);
                }
                if (filename == row.filename) {
                    $scope.deletetempfilename.push(row);
                }

            });
            $scope.files = $scope.tempfiles;
            $scope.bunker.files = $scope.tempfilename;
            if ($scope.bunker.files1 == null || $scope.bunker.files1 == '' || $scope.bunker.files1 == undefined) {
                $scope.bunker.files1.push($scope.deletetempfilename[0]);
            } else {
                $scope.bunker.files1.push($scope.deletetempfilename[0]);
            }

        }
    $scope.reset = function() {
        $scope.bunker=[];
        var url = 'app/bunkerSurveyor/edit?bunkerCode=' + bunkerCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.bunker   =  data.bunkerSurveyorBean;
               
              //  $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
  
    
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.bunker;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/bunkerSurveyor/update';
        $http({
            url : myURL,
            data : updateData,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
           // $scope.cancel();
            if(data.success==true){
                /*
                

                
                 if ($scope.files.length > 0) {

                     angular.forEach($scope.files, function(files, index) {
                         var frmData = new FormData();
                         frmData.append("file", files);
                         frmData.append("dbCode", data.dbCode);
                         $.ajax({
                             type : "POST",
                             url : "app/databank/saveuploadfile",
                             data : frmData,
                             contentType : false,
                             processData : false,
                             success : function(result) {
                                
                                 logger.logSuccess(" Updated Successfully");
                                 $location.path("/pricing/databank/databanklist");
                                 $scope.cancel();
                               
                             }
                         });
                     });

                 }
                 
               logger.logSuccess(" Updated Successfully");
               $scope.cancel();
             
                
            */
                if ($scope.files.length > 0) {
                    for (var i=0; i <$scope.files.length ;i++ ){
                    angular.forEach($scope.files[i], function(files, index) {
                        var frmData = new FormData();
                        frmData.append("file", files);
                        frmData.append("surveyorNo", data.bunkerCode);
                        $.ajax({
                            type : "POST",
                            url : "app/bunkerSurveyor/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                    });
                }

                }

                logger.logSuccess(" Updated Successfully");
                $location.path("/bunkerSurveyor/list");
            }else{
                if (data.message != null && data.message!='') {
                    logger.logError(data.message);                    
                } else {
                    logger.logError("Not Updated!");
                }
            }
        }).error(function(data) {
            logger.logError("Error!");
        });
        }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       }

    };
    
    
    var dropzone = false; //is dropzone used? True or false. Default - false. True if used.
    var total_bytes_uploaded = 0;
    var limit_size = 512000;  // 500 KB * 1024 byte/KB = 512000 bytes.



    // DROP ZONE
    function handleFileSelect2(evt) {
        //total_bytes_uploaded = 0;
        evt.stopPropagation();
        evt.preventDefault();
        dropzone = true;
        handleFileSelect3(evt, dropzone);
        dropzone = false;
    }

    function handleDragOver(evt) {
        evt.stopPropagation();
        evt.preventDefault();
        evt.dataTransfer.dropEffect = 'copy'; // Explicitly show this is a copy.
    }

    // Setup the Drag n' Drop listeners.
//    var dropZone = document.getElementById('drop_zone');
//    dropZone.addEventListener('dragover', handleDragOver, false);
//    dropZone.addEventListener('drop', handleFileSelect2, false);
    
    var dropZone = document.getElementById('drop_zone');
    if(dropZone){
        dropZone.addEventListener('dragover', handleDragOver, false);
        dropZone.addEventListener('drop', handleFileSelect2, false); 
    }





    // PROGRESS BAR
    var reader;
    var progress = document.querySelector('.percent');

    function updateProgress(evt) {
        // evt is a ProgressEvent.
        if (evt.lengthComputable) {
            var percentLoaded = Math.round((evt.loaded / evt.total) * 100);
            // Increase the progress bar length.
            if (percentLoaded < 100) {
                progress.style.width = percentLoaded + '%';
                progress.textContent = percentLoaded + '%';
            }
        }
    }

    function abortRead() {
        reader.abort();
    }

    function errorHandler(evt) {
        switch (evt.target.error.code) {
            case evt.target.error.NOT_FOUND_ERR:
                alert('File Not Found!');
                break;
            case evt.target.error.NOT_READABLE_ERR:
                alert('File is not readable');
                break;
            case evt.target.error.ABORT_ERR:
                break; // noop
            default:
                alert('An error occurred reading this file.');
        }
    }

    function handleFileSelect3(evt, dropzone) {
        debugger;
        total_bytes_uploaded = 0;   //reset total bytes counting
        if(dropzone==true){
            var dropbox_files = evt.dataTransfer.files; //evt.dataTransfer.files not available inside reader.onload, so store this here.
        }
        // Reset progress indicator on new file selection.
        progress.style.width = '0%';
        progress.textContent = '0%';
        reader = new FileReader();
        reader.onerror = errorHandler;
        reader.onprogress = updateProgress;
        reader.onabort = function (e) {
            alert('File read cancelled');
        };
        reader.onloadstart = function (e) {
            document.getElementById('progress_bar').className = 'loading';
        };
        reader.onload = function (e) {
            // Ensure that the progress bar displays 100% at the end.
            progress.style.width = '100%';
            progress.textContent = '100%';
            setTimeout("document.getElementById('progress_bar').className='';", 2000);
            
            //fill result file-list for 3-rd example
            //___BEGIN___
            var files = (dropzone==true)? dropbox_files : evt.target.files; // FileList object
            
            // files is a FileList of File objects. List some properties.
            var output = [];
            for (var i = 0, f; f = files[i]; i++) {
                total_bytes_uploaded = total_bytes_uploaded+f.size;
                output.push('<li><strong>', escape(f.name), '</strong> (', f.type || 'n/a', ') - ',
                f.size, ' bytes, last modified: ',
                f.lastModifiedDate ? f.lastModifiedDate.toLocaleDateString() : 'n/a',
                    '</li>');
            }
            debugger;
            if(files.length >0){
            $scope.files.push(files);
            }
            
            //filelist generated...
            
            if(total_bytes_uploaded>limit_size){
                //add oversize notification...
                output.push('<li><strong><font color="red">total_size (',total_bytes_uploaded,' bytes) > limit_size (',limit_size,' bytes)</font></string></li>');
            }
            document.getElementById('file_list3').innerHTML = '<ul>' + output.join('') + '</ul>';
            //___END___
        };
        
        // Read in the file as a binary string.
        if(dropzone!=true && typeof evt.target.files[0] == 'undefined'){}//if not dropzone, but no any files, maybe selected empty file... Do nothing in this case...
        else{//else, try to read
            reader.readAsBinaryString(
                (dropzone==true)                    //if files uploaded using dropzone
                    ?   evt.dataTransfer.files[0]   //read this
                    :   evt.target.files[0]         //if by selecting files - read this.
            );
        }
    }

//    document.getElementById('files1').addEventListener('change', handleFileSelect3, false);
    var dropZone1 = document.getElementById('files1');
    if(dropZone1){
        addEventListener('change', handleFileSelect3, false);
    } 
    
});


app.controller('bunkerSurveyorEditRateReqCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {
    //CKEDITOR.loadFullCoreTimeout = 5;

    var path = $location.path();
    var splitPath = path.split("/");
    var bunkerCode = splitPath[splitPath.length - 1];

    $scope.bunker = {
            type:'',
            surveyDate:'',
            voyage:'',
            vessel:'',
            port : '',
            bunkerconfNumber : '',
            surveyor : '',
            surveyFee : '',
            inv : '',
            poExistCond : '',
            files : [],
            files1 : []
        }
        
    if($('#form_code_id').val()==undefined || $('#form_code_id').val()=='' || $('#form_code_id').val() ==null){
        $('#form_code_id').val("F3609")
    }
   $scope.getDropdownvalue = function() {
       $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
           $scope.currencyList = datas;
           }).error(function(datas) {
       });       
       $scope.surveyorTypeList = [ {"id" : "Bunker Quantity Survey","text" : "Bunker Quantity Survey"},
                                   {"id" : "Bunker ROB Survey","text" : "Bunker ROB Survey"}
                                  ];

       $http.get('app/bunkerSurveyor/getsurveyorlist').success(function(datas) {
           $scope.supplierList = datas.lCommonUtilityBean;
           console.log("$scope.supplierList::::::::::::::::::::");
           console.log($scope.supplierList);
           }).error(function(datas) {
       });
    };
    $scope.getDropdownvalue ();
    

      $scope.$watch('bunker.surveyor', function(newValue, oldValue) {
           if ($scope.bunker.surveyor != '' && $scope.bunker.surveyor != undefined && $scope.bunker.type != '' && $scope.bunker.type != undefined) {
               $http.get('app/bunkerSurveyor/getsurveyorfee?surveyor='+$scope.bunker.surveyor +'&type='+$scope.bunker.type).success(function(datas) {
                   $scope.rowCollection = datas.lCommonUtilityBean;
                   var size=datas.lCommonUtilityBean.length-1;
                   if ($scope.bunker.surveyFee != null && $scope.bunker.surveyFee != '' && $scope.bunker.surveyFee != 0) {
					} else {
                   		$scope.bunker.surveyFee =$scope.rowCollection[size].id;
					}
                   if ($scope.rowCollection[size].id == 0) {
						$scope.bunker.surveyFee = '';
					}
                   $scope.bunker.currencyCode=$scope.rowCollection[size].currencyCode;
             }).error(function(data) {
               });
          } else {
           }
       });
    /// currency ----------------------------------
      $scope.$watch('bunker.currencyCode', function(newValue, oldValue) {
        if(newValue!=undefined && newValue!=null && newValue!=''){
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                $scope.exchangeRate = data.exchangeRate;
            }); 
        }
    })     
    $scope.tcToBcAmtCalculation= function(tcAmount){
        if(tcAmount!=undefined && tcAmount!=0 && tcAmount!=''){
            if($scope.exchangeRate!=undefined 
                    && $scope.exchangeRate!=0 && $scope.exchangeRate!=""){
                var bcAmt = Number((parseFloat(tcAmount) / $scope.exchangeRate));
                $scope.bunker.surveyFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }else{
                $scope.exchangeRate=1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.exchangeRate));
                $scope.bunker.surveyFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }
      
    }
    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0
            
        return value;
    }  
    
    
    
    
    
    
    
    
    $scope.cancel = function() {
        $state.go('app.commercial.bunkerSurveyor.list');
    };

	$scope.isEdit = true;
	$scope.foquantityCon = false;
	$scope.goquantityCon = false;
	$scope.vlsfoquantityCon = false;
	$scope.lsmgoquantityCon = false;
	var url = 'app/bunkerSurveyor/editRateReq?bunkerCode=' + bunkerCode;
	$http.get(url).success(function(data) {
		if (data.success == true) {
			$scope.bunker = data.bunkerSurveyorBean;
			$scope.bunker.files = data.files;
			$scope.bunker.files1 = [];
			if ($scope.bunker.surveyFee == 0) {
				$scope.bunker.surveyFee = '';
			}

			if ($scope.bunker.bunkerconfNumber != null && $scope.bunker.bunkerconfNumber != '' && $scope.bunker.bunkerconfNumber != undefined) {
				$http.get('app/bunkerSurveyor/getPODetails?bunkerconfNumber=' + $scope.bunker.bunkerconfNumber +'&surveyCode='+$scope.bunker.surveyNo).success(function(datas) {
					if ($scope.bunker.surveyorDate == null || $scope.bunker.surveyorDate == '' || $scope.bunker.surveyorDate === undefined) {
						$scope.bunker.surveyorDate = datas.bunkerSurveyorBean.surveyorDate;
					}
					if ($scope.bunker.foquantity == 0) {
						if (datas.bunkerSurveyorBean.foquantity != null && datas.bunkerSurveyorBean.foquantity > 0) {
							$scope.bunker.foquantity = datas.bunkerSurveyorBean.foquantity;
							$scope.foquantityCon = true;
						}
					} else if ($scope.bunker.foquantity > 0) {
							$scope.foquantityCon = true;
					}
					if ($scope.bunker.goquantity == 0) {
						if (datas.bunkerSurveyorBean.goquantity != null && datas.bunkerSurveyorBean.goquantity > 0) {
							$scope.bunker.goquantity = datas.bunkerSurveyorBean.goquantity;
							$scope.goquantityCon = true;
						}
					} else if ($scope.bunker.goquantity > 0) {
							$scope.goquantityCon = true;
					}
					if ($scope.bunker.vlsfoquantity == 0) {
						if (datas.bunkerSurveyorBean.vlsfoquantity != null && datas.bunkerSurveyorBean.vlsfoquantity > 0) {
							$scope.bunker.vlsfoquantity = datas.bunkerSurveyorBean.vlsfoquantity;
							$scope.vlsfoquantityCon = true;
						}
					} else if ($scope.bunker.vlsfoquantity > 0) {
							$scope.vlsfoquantityCon = true;
					}
					if ($scope.bunker.lsmgoquantity == 0) {
						if (datas.bunkerSurveyorBean.lsmgoquantity != null && datas.bunkerSurveyorBean.lsmgoquantity > 0) {
							$scope.bunker.lsmgoquantity = datas.bunkerSurveyorBean.lsmgoquantity;
							$scope.lsmgoquantityCon = true;
						}
					} else if ($scope.bunker.lsmgoquantity > 0) {
							$scope.lsmgoquantityCon = true;
					}
					$scope.bunker.port = datas.bunkerSurveyorBean.port;
					$scope.bunker.poExistCond = datas.poExistCond;
				}).error(function(data) {
				});
			}
		}

	});

       
        $rootScope.uploadFile = function(element) {
            $scope.excelfile = element.files[0];
        }
        $scope.files = [];
        $scope.bunker.files = [];
        $scope.adduploadfiles = function() {
            var obj = []

            if ($scope.checkundefined($scope.excelfile)) {
                logger.logError("Please select the file");
            } else {
                obj = $filter('filter')($scope.bunker.files, {
                    filename : $scope.excelfile.name
                }, true);
            }

            if (obj != undefined && obj.length > 0) {
                logger.logError($scope.excelfile.name + " same file already added");
            } else {
                $scope.files.push($scope.excelfile);
                $scope.bunker.files.push({
                    filename : $scope.excelfile.name,
                    filepath : '',
                    quotation : ''
                });

            }

        }

        $scope.downloadNewFile = function(id) {
            $("#tbnewExport" + id).bind('click', function() {
                // alert('clicked');

            });
            $("#tbnewExport" + id).simulateClick('click');
        }
        $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click(); // IE
                }
            });
        }
        $scope.checkundefined = function(value) {
            var invalid = false;
            if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
                invalid = true;
            }
            return invalid;

        }

        $scope.deleteuploadfiles = function(filename) {
            $scope.tempfiles = [];
            $scope.tempfilename = [];
            $scope.deletetempfilename = [];
            angular.forEach($scope.files, function(row, index) {
                if (filename != row.name) {
                    $scope.tempfiles.push(row);
                }

            });

            angular.forEach($scope.bunker.files, function(row, index) {
                if (filename != row.filename) {
                    $scope.tempfilename.push(row);
                }
                if (filename == row.filename) {
                    $scope.deletetempfilename.push(row);
                }

            });
            $scope.files = $scope.tempfiles;
            $scope.bunker.files = $scope.tempfilename;
            if ($scope.bunker.files1 == null || $scope.bunker.files1 == '' || $scope.bunker.files1 == undefined) {
                $scope.bunker.files1.push($scope.deletetempfilename[0]);
            } else {
                $scope.bunker.files1.push($scope.deletetempfilename[0]);
            }

        }
    $scope.reset = function() {
        
    $scope.bunker = {
            type:'',
            surveyDate:'',
            voyage:'',
            vessel:'',
            port : '',
            bunkerconfNumber : '',
            surveyor : '',
            surveyFee : '',
            inv:'',
            files : [],
            files1 : []
        }
        
        var url = 'app/bunkerSurveyor/editRateReq?bunkerCode=' + bunkerCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.bunker   =  data.bunkerSurveyorBean;
                $scope.bunker.files   =  data.files;
                $scope.bunker.files1   = [];
                
                if ($scope.bunker.bunkerconfNumber != null && $scope.bunker.bunkerconfNumber != '' && $scope.bunker.bunkerconfNumber != undefined) {
                   $http.get('app/bunkerSurveyor/fetchDetails?bunkerconfNumber='+$scope.bunker.bunkerconfNumber).success(function(datas) {
                       $scope.bunker.surveyorDate = datas.bunkerSurveyorBean.surveyorDate;
                       $scope.bunker.quantity = datas.bunkerSurveyorBean.quantity;
                       $scope.bunker.port = datas.bunkerSurveyorBean.port;
                   }).error(function(data) {
                   });
				}
            }
             
        });

    };
    $scope.updateRateReq = function(TenderCalenderForm,tenderCalendar) {
  
    
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.bunker;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/bunkerSurveyor/updateFromRateReq';
        $http({
            url : myURL,
            data : updateData,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
           // $scope.cancel();
            if(data.success==true){
                if ($scope.files.length > 0) {
                    for (var i=0; i <$scope.files.length ;i++ ){
                    angular.forEach($scope.files[i], function(files, index) {
                        var frmData = new FormData();
                        frmData.append("file", files);
                        frmData.append("surveyorNo", data.bunkerCode);
                        $.ajax({
                            type : "POST",
                            url : "app/bunkerSurveyor/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                    });
                }

                }

                logger.logSuccess(" Updated Successfully");
                $location.path("/bunkerSurveyor/list");
            }else{
                if (data.message != null && data.message!='') {
                    logger.logError(data.message);                    
                } else {
                    logger.logError("Not Updated!");
                }
            }
        }).error(function(data) {
            logger.logError("Error!");
        });
        }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       }

    };
    
    
    var dropzone = false; //is dropzone used? True or false. Default - false. True if used.
    var total_bytes_uploaded = 0;
    var limit_size = 512000;  // 500 KB * 1024 byte/KB = 512000 bytes.



    // DROP ZONE
    function handleFileSelect2(evt) {
        //total_bytes_uploaded = 0;
        evt.stopPropagation();
        evt.preventDefault();
        dropzone = true;
        handleFileSelect3(evt, dropzone);
        dropzone = false;
    }

    function handleDragOver(evt) {
        evt.stopPropagation();
        evt.preventDefault();
        evt.dataTransfer.dropEffect = 'copy'; // Explicitly show this is a copy.
    }

    // Setup the Drag n' Drop listeners.
//    var dropZone = document.getElementById('drop_zone');
//    dropZone.addEventListener('dragover', handleDragOver, false);
//    dropZone.addEventListener('drop', handleFileSelect2, false);
    
    var dropZone = document.getElementById('drop_zone');
    if(dropZone){
        dropZone.addEventListener('dragover', handleDragOver, false);
        dropZone.addEventListener('drop', handleFileSelect2, false); 
    }





    // PROGRESS BAR
    var reader;
    var progress = document.querySelector('.percent');

    function updateProgress(evt) {
        // evt is a ProgressEvent.
        if (evt.lengthComputable) {
            var percentLoaded = Math.round((evt.loaded / evt.total) * 100);
            // Increase the progress bar length.
            if (percentLoaded < 100) {
                progress.style.width = percentLoaded + '%';
                progress.textContent = percentLoaded + '%';
            }
        }
    }

    function abortRead() {
        reader.abort();
    }

    function errorHandler(evt) {
        switch (evt.target.error.code) {
            case evt.target.error.NOT_FOUND_ERR:
                alert('File Not Found!');
                break;
            case evt.target.error.NOT_READABLE_ERR:
                alert('File is not readable');
                break;
            case evt.target.error.ABORT_ERR:
                break; // noop
            default:
                alert('An error occurred reading this file.');
        }
    }

    function handleFileSelect3(evt, dropzone) {
        debugger;
        total_bytes_uploaded = 0;   //reset total bytes counting
        if(dropzone==true){
            var dropbox_files = evt.dataTransfer.files; //evt.dataTransfer.files not available inside reader.onload, so store this here.
        }
        // Reset progress indicator on new file selection.
        progress.style.width = '0%';
        progress.textContent = '0%';
        reader = new FileReader();
        reader.onerror = errorHandler;
        reader.onprogress = updateProgress;
        reader.onabort = function (e) {
            alert('File read cancelled');
        };
        reader.onloadstart = function (e) {
            document.getElementById('progress_bar').className = 'loading';
        };
        reader.onload = function (e) {
            // Ensure that the progress bar displays 100% at the end.
            progress.style.width = '100%';
            progress.textContent = '100%';
            setTimeout("document.getElementById('progress_bar').className='';", 2000);
            
            //fill result file-list for 3-rd example
            //___BEGIN___
            var files = (dropzone==true)? dropbox_files : evt.target.files; // FileList object
            
            // files is a FileList of File objects. List some properties.
            var output = [];
            for (var i = 0, f; f = files[i]; i++) {
                total_bytes_uploaded = total_bytes_uploaded+f.size;
                output.push('<li><strong>', escape(f.name), '</strong> (', f.type || 'n/a', ') - ',
                f.size, ' bytes, last modified: ',
                f.lastModifiedDate ? f.lastModifiedDate.toLocaleDateString() : 'n/a',
                    '</li>');
            }
            debugger;
            if(files.length >0){
            $scope.files.push(files);
            }
            
            //filelist generated...
            
            if(total_bytes_uploaded>limit_size){
                //add oversize notification...
                output.push('<li><strong><font color="red">total_size (',total_bytes_uploaded,' bytes) > limit_size (',limit_size,' bytes)</font></string></li>');
            }
            document.getElementById('file_list3').innerHTML = '<ul>' + output.join('') + '</ul>';
            //___END___
        };
        
        // Read in the file as a binary string.
        if(dropzone!=true && typeof evt.target.files[0] == 'undefined'){}//if not dropzone, but no any files, maybe selected empty file... Do nothing in this case...
        else{//else, try to read
            reader.readAsBinaryString(
                (dropzone==true)                    //if files uploaded using dropzone
                    ?   evt.dataTransfer.files[0]   //read this
                    :   evt.target.files[0]         //if by selecting files - read this.
            );
        }
    }

//    document.getElementById('files1').addEventListener('change', handleFileSelect3, false);
    var dropZone1 = document.getElementById('files1');
    if(dropZone1){
        addEventListener('change', handleFileSelect3, false);
    } 
    
});