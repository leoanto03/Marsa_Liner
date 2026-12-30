/**
 * 
 *//**
 * 
 */'use strict';

app.controller('LabInvoiceConfirmationAddctrl', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
 
    
    $scope.cancel = function() {
        $state.go('app.commercial.bunkerLab.labInvoiceConfirmation');
    };

    $scope.reset=function(){
        $scope.bunker=[];
       
    }

    $scope.supplierList = [];
    $scope.isEdit = false;
    $scope.bunker = {
            type:'',
            vendorDate:'',
            voyage:'',
            vessel:'',
            port : '',
            bunkerconfNumber : '',
            vendor : '',
            vendorFee : '',
            id:'',
            remarks :'',
            quantity:0.0,
            sfoquantity:0.0,
            sgoquantity:0.0,
            inv : '',
            files : []
       //     bunkerCode : ''
         

        }
    

 
   
    
    $scope.save = function(TenderCalenderForm,tenderCalendar) {
     
             if (!($scope.files.length == 0)) {
            if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
          
            
            var SaveData = $scope.bunker;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/labInvoiceConf/add';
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
                 
                    if ($scope.files.length > 0) {
                        for (var i=0; i <$scope.files.length ;i++ ){
                            angular.forEach($scope.files[i], function(files, index) {
                             var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("vendorNo", data.bunkerCode);
                            $.ajax({
                                type : "POST",
                                url : "app/labInvoiceConf/saveuploadfile",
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
               $location.path("/labInvoiceConfirmation/list");
               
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
    $scope.$watch('bunker.vessel', function(newValue, oldValue) {
        if (newValue != null && newValue != '' && newValue != undefined) {
            // if('bunker.type=="Bunker Quantity Survey"'){
            $http.get('app/labInvoiceConf/getbunkerno?vessel='+$scope.bunker.vessel).success(function(datas) {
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

               $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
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
      
       $scope.surveyorTypeList = [ {"id" : "Others","text" : "Others"} ];

     
       $http.post('app/labInvoiceConf/getSupplierList').success(function(datas) {
           $scope.supplierList = datas.labList;
           console.log("$scope.supplierList::::::::::::::::::::");
           console.log($scope.supplierList);
           }).error(function(datas) {
               
       });
    
       
       $scope.$watch('bunker.vendor', function(newValue, oldValue) {
           var tempvoyagelist = [];
           if ($scope.bunker.vendor != '' && $scope.bunker.vendor != undefined && $scope.bunker.type != '' && $scope.bunker.type != undefined) {
               
               $http.get('app/labInvoiceConf/getvendorfee?vendor='+$scope.bunker.vendor +'&type='+$scope.bunker.type).success(function(datas) {
                 //  $scope.FeeList = datas.lCommonUtilityBean;
                   $scope.rowCollection = datas.lCommonUtilityBean;
                   var size=datas.lCommonUtilityBean.length-1;
                 //  alert($scope.rowCollection[size].charter_To_Period)
                 //  $scope.ch.fromDate=$scope.rowCollection[size].charter_To_Period
                   $scope.bunker.vendorFee =$scope.rowCollection[size].id;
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
      
               $scope.$watch('bunker.type==="Others"', function(newValue, oldValue) {
                   $scope.bunker.vessel = '';
                   $scope.bunker.port = '';
                   $scope.bunker.vendorDate = '';
                   $scope.bunker.vendor = '';
                   $scope.bunker.vendorFee = ''; 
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

               $http.get('app/labInvoiceConf/fetchDetails?bunkerconfNumber='+newValue).success(function(datas) {
                   /*$scope.bunker.voyage = datas.bunkerSurveyorBean.voyage;
                   $scope.bunker.vessel = datas.bunkerSurveyorBean.vessel;*/
                   $scope.bunker.vendorDate = datas.labInvoiceConfBean.vendorDate;
                   $scope.bunker.quantity = datas.labInvoiceConfBean.quantity;
                   $scope.bunker.port = datas.labInvoiceConfBean.port;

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
                   $scope.polList = datas.portList;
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
                   $scope.bunker.vendorFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               }else{
                   $scope.exchangeRate=1;
                   var bcAmt = Number((parseFloat(tcAmount) / $scope.exchangeRate));
                   $scope.bunker.vendorFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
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

app.controller('LabInvoiceConfirmationEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog,sharedProperties, $stateParams, utilsService,toaster,validationService) {
    //CKEDITOR.loadFullCoreTimeout = 5;

   /* var path = $location.path();
    var splitPath = path.split("/");
    var bunkerCode = splitPath[splitPath.length - 1];*/
    
    var maybeObject = {};
    maybeObject =  $stateParams.bunkerCode;
    console.log(maybeObject);
    //$scope.supplierList = [];
    $scope.isEdit = true;
    
    $scope.bunker = {
            type:'',
            vendorDate:'',
            voyage:'',
            vessel:'',
            port : '',
            bunkerconfNumber : '',
            vendor : '',
            vendorFee : '',
            inv:'',
            remarks :'',
            quantity:0.0,
            sfoquantity:0.0,
            sgoquantity:0.0,
            files : [],
            files1 : [],
            filename : '',
            filePath : ''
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
       
       $scope.surveyorTypeList = [ {"id" : "Others","text" : "Others"} ];


       $http.post('app/labInvoiceConf/getSupplierList').success(function(datas) {
           $scope.supplierList = datas.labList;
           console.log("$scope.supplierList::::::::::::::::::::");
           console.log($scope.supplierList);
           }).error(function(datas) {
               
       });

       
       if('bunker.type=="Bunker Quantity Survey"'){
           $http.get('app/labInvoiceConf/getbunkerno').success(function(datas) {
               $scope.bunkerList = datas.lCommonUtilityBean;
           }).error(function(data) {
           });
          
           $scope.$watch('bunker.bunkerconfNumber', function(newValue, oldValue) {
               var tempvoyagelist = [];
               if (newValue != '' && newValue != undefined) {

                   $http.get('app/labInvoiceConf/fetchDetails?bunkerconfNumber='+newValue).success(function(datas) {
                       /*$scope.bunker.voyage = datas.bunkerSurveyorBean.voyage;
                       $scope.bunker.vessel = datas.bunkerSurveyorBean.vessel;*/
                       $scope.bunker.vendorDate = datas.labInvoiceConfBean.vendorDate;
                       $scope.bunker.quantity = datas.labInvoiceConfBean.quantity;
                       $scope.bunker.port = datas.labInvoiceConfBean.port;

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

                   $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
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
                $scope.bunker.vendorFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }else{
                $scope.exchangeRate=1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.exchangeRate));
                $scope.bunker.vendorFee = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }
      
    }
    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0
            
        return value;
    }  
    
    $scope.FetchingValues = function() { 
    if (maybeObject == undefined) {
        var type = $scope.bunker.type;
        var vendorDate = $scope.bunker.vendorDate; 
        var voyage = $scope.bunker.voyage;
        var vessel = $scope.bunker.vessel;
        var port = $scope.bunker.port;
        var bunkerconfNumber = $scope.bunker.bunkerconfNumber;
        var vendor = $scope.bunker.vendor;
        var inv = $scope.bunker.inv;
        var files = $scope.bunker.files;
        var remarks = $scope.bunker.remarks;
        var quantity = $scope.bunker.quantity;
        var sfoquantity = $scope.bunker.sfoquantity;
        var sgoquantity = $scope.bunker.sgoquantity;
        $scope.isEdit = false;
    } else { 
        $http.post('app/labInvoiceConf/edit', maybeObject).success(function(result) {

            if (result.isEdit == false) {
                logger.logError("Please Try Again");
        }else {
            console.log("result::::::::::::::::;EDIT_DATA");
            console.log(result);

            $scope.isEdit = true;
            $scope.bunker.currencyCode = result.labInvoiceConfBean.currencyCode;
            $scope.bunker.type = result.labInvoiceConfBean.type;
            $scope.bunker.vendorDate = result.labInvoiceConfBean.vendorDate;
            $scope.bunker.voyage = result.labInvoiceConfBean.voyage;
            $scope.bunker.vessel = result.labInvoiceConfBean.vessel;
            $scope.bunker.port = result.labInvoiceConfBean.port;
            $scope.bunker.bunkerconfNumber = result.labInvoiceConfBean.bunkerconfNumber;
            $scope.bunker.vendor = result.labInvoiceConfBean.vendor;
            $scope.bunker.vendorFee = result.labInvoiceConfBean.vendorFee;
            $scope.bunker.inv = result.labInvoiceConfBean.inv;   
            $scope.bunker.remarks = result.labInvoiceConfBean.remarks; 
            $scope.bunker.quantity = result.labInvoiceConfBean.quantity; 
            $scope.bunker.sfoquantity = result.labInvoiceConfBean.sfoquantity; 
            $scope.bunker.sgoquantity = result.labInvoiceConfBean.sgoquantity;
            $scope.bunker.files = result.files;
            $scope.bunker.files1 = [];  
            $scope.bunker.bunkerCode = result.labInvoiceConfBean.bunkerCode;

            }
        

        }).error(function(data) {
            console.log("data" + data);
        });
    
    }
    }
    
    $scope.FetchingValues(sharedProperties.getObject());
    
    
    
    
    $scope.cancel = function() {
        $state.go('app.commercial.bunkerLab.labInvoiceConfirmation');
    };

   /* $scope.isEdit = true;
    var bunkerCode = $location.search().bunkerCode;
        var url = 'app/labInvoiceConf/edit?bunkerCode=' + bunkerCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("EDIT data"); 
             
                console.log(data);

                $scope.bunker   =  data.labInvoiceConfBean;
                $scope.bunker.files   =  data.files;
                $scope.bunker.files1   = [];


              //  $scope.databank.isEdit = data.isEdit;                
            }
             
        });*/
  
       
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
        
        $scope.bunker.files = $scope.files;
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
        var url = 'app/labInvoiceConf/edit?bunkerCode=' + bunkerCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.bunker   =  data.labInvoiceConfBean;
               
              //  $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
  
    if (!($scope.files.length == 0)) {
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.bunker;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/labInvoiceConf/update';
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
                        frmData.append("vendorNo", data.bunkerCode);
                        $.ajax({
                            type : "POST",
                            url : "app/labInvoiceConf/saveuploadfile",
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
                $location.path("/labInvoiceConfirmation/list");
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

		else {
			toaster.pop('error', "Please fill the required fields",
				logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
		}
	} else {
		logger.logError("File Upload is Required");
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
