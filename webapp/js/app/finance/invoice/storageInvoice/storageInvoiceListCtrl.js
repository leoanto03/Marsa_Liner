'use strict';
app.controller('storageInvoiceCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal,$filter, utilsService, sharedProperties, $state,$window,$controller) {

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
    $scope.hideDownloadIcon= true;
    
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
      
    $('#validFromDate1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    
    $('#validToDate1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    
  
    $scope.fromToPurInvList=[];
    
    $scope.storageInvoice = {
            linecode : '',
            rotation : '', 
            invoice : '',
            linecode1 : '',
            rotation1 : '',
            invoice1 : '',
            mloshtname : '',
            activityType : '',
            referenceNo : '',
            fileName : '',
            fromDate : '',
            toDate : '',
            customer : '',
            customerName : '',
            frDate : '',
            tDate : '',
            mlomastershortname : ''
      };
    
 
    $scope.getList = function() {
        var url = 'app/storageInvoice/list'
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lCountryBean)) {
                $scope.rowCollection = data.lCountryBean;
                sharedProperties.setObject($scope.emptyObject);
               /* var fileName = data.lCountryBean.fileName;
                if(fileName != null && fileName != ''){
                    $scope.isView = true;                  
                }*/
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
       // $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    $scope.linecodeList = [{id:'MARSALINER',text:'MARSALINER'},
                      {id:'TGX',text:'TGX'},
                      {id:'TASS',text:'TASS'},
                      /*{id:'Trade',text:'Trade'},
                      {id:'Agent',text:'Agent'},
                      {id:'Customer Service',text:'Customer Service'}*/
    ];
  $scope.clearData=function(obj){
          if(obj=='MLO'){
            $scope.quotation.mloshtname='';
            $('#mloshortname_id .selectivityId').click();
        }
    }
  $scope.deleteRow = function(subGroupAcctCode, index) {
      ngDialog.openConfirm().then(function() {
          var myURL = 'app/storageInvoice/delete';
          $http({
              method : 'post',
              url : myURL,
              data : subGroupAcctCode,
          }).success(function(data) {
              if (data == false) {
                  var tableData = $scope.rowCollection;
                  $scope.rowCollection.splice(index, 1);
                  logger.logSuccess("Deleted Successfully");
                  $scope.getList();
              } else {
                  logger.logError("Error in deleting Record!");
              }
          }).error(function(data) {
              logger.logSuccess("Error in Delete!");
          });
      });

  };
    $scope.getDropdownvalue = function() {
        $scope.mlomastershortname = [];
        var templist = [];
        $scope.payerList = [];
        $http.get('app/commonUtility/mlomaster').success(function(datas) {
            $scope.mlomastershortname = datas.commonUtilityBean;
            $scope.defaultdata = angular.copy($scope.mlomastershortname);

            angular.forEach($scope.defaultdata, function(list, index) {
                var text = list.id;
                list.id = list.text;
                var id = list.text;
                list.text = list.id + '-' + text;
                templist.push(list);
            });
            $scope.mlomastershortname = templist;
        }).error(function(data) {
        });             
    }
    $scope.getDropdownvalue();  
    
    // activity type list
    $scope.activityTypeList = [];
    $http.get('app/storageInvoice/getActivityTypeList').success(function(datas) {
        $scope.activityTypeList = datas;           
    }).error(function(data) {
    });
    
    
 // get reference no list
    $scope.referenceList = [];
    $http.get('app/storageInvoice/getReferenceNo').success(function(datas) {
        $scope.referenceList = datas;           
    }).error(function(data) {
    });
    

/*    $scope.uploadall=function(){
        
        if($scope.storageInvoice.linecode == "" && $scope.storageInvoice.linecode != null  && $scope.storageInvoice.linecode !== undefined)   
            logger.logError("Please select  Line Code");
        else if($scope.storageInvoice.rotation=="" && $scope.storageInvoice.rotation != null && $scope.storageInvoice.rotation !== undefined)  
            logger.logError("Please mention the Rotation No!");
        else if($scope.storageInvoice.invoice=="" && $scope.storageInvoice.invoice != null && $scope.storageInvoice.invoice !== undefined)  
            logger.logError("Please select invoice!");    
        else{
         ngDialog.open({
             template : 'containerfileuploadall',
             scope : $scope,
             className : 'ngdialog-theme-plain',
             showClose : false,
             closeByDocument : false,
             closeByEscape : false

         });
        }
    }*/
    
    $scope.closeThisDialogall=function(){
        ngDialog.close();
    }
    /*$rootScope.uploadFileall = function(element) {
        $scope.excelfile = element.files[0];
    }*/
    /*$rootScope.uploadcontainerall = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
         for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);                    
                $.ajax({
                    type : "POST",
                    url : 'app/storageInvoice/uploadlistfile?linecode=' + $scope.storageInvoice.linecode+ '&rotation=' + $scope.storageInvoice.rotation + '&invoice=' + $scope.storageInvoice.invoice,
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        if (result.success == false) {
                            logger.logError("Error in File Upload!!");
                        for (var i = 0; i < result.errorList.length; i++) {
                                logger.logError(result.errorList[i]);
                            }
                        }else{
                             logger.logSuccess("uploaded successfully!");
                            $scope.getList();
                        }
                        }
                     });
                   }
               }
     }*/
    // upload file
    
    $scope.viewInvoiceHeader = {
            
            files : [] 
 
    };
    
    
 $rootScope.uploadFile = function(element) {
     $scope.file = element.files[0];
 }
    //upload
    $scope.files = [];
    
    $scope.adduploadfiles = function() {
//        alert(1);
        var obj = []
        debugger

        if ($scope.checkundefined($scope.file)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.viewInvoiceHeader.files, {
                filename : $scope.file.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.file.name + " same file already added");
        } else {
            $scope.files.push($scope.file);
            $scope.viewInvoiceHeader.files.push({
                filename : $scope.file.name,
                filepath : '',
                viewInvoiceHeader : ''
            });

            $scope.file
        }
        
        
        

    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    
    
    $scope.deleteuploadfiles = function(filename) {
//      alert(2);
      $scope.tempfiles = [];
      $scope.tempfilename = [];
      angular.forEach($scope.files, function(value, index) {
          if (filename != value.name) {
              $scope.tempfiles.push(value);
          }

      });

      angular.forEach($scope.viewInvoiceHeader.files, function(value, index) {
          if (filename != value.filename) {
              $scope.tempfilename.push(value);
          }

      });
      $scope.files = $scope.tempfiles;
      $scope.viewInvoiceHeader.files = $scope.tempfilename;

  }
  
    
   
$scope.upload = function() {
    var referenceNo = $scope.storageInvoice.referenceNo;
    if(referenceNo != null && referenceNo != undefined && referenceNo != ''){
        
        if ($scope.files.length > 0) {

            angular.forEach($scope.files, function(files, index) {
                var frmData = new FormData();
                var referenceNo = $scope.storageInvoice.referenceNo;
                frmData.append("file", files);
                frmData.append("referenceNo", referenceNo);
                $.ajax({
                    type : "POST",
                    url : "app/storageInvoice/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                    }
                });
                logger.logSuccess("Upload successfully!");
                $scope.getList();
//                $state.go('app.finance.invoice.miscinvoicerequest');
            });
            
        }else{
            logger.logError("Please select the File");
        } 
        }else{
            logger.logError("Please select the Reference Number");
        }            
    
    }

//download file
    $scope.download = function(refernceNo,fileName) {
        /*$('#exportXl').append('<div id="exportXl"></div>');
        var file = '<a id="tbExcelExport" stype="display:none" href="/home/paragon/Desktop/Ranjini/WorkSpace/PAPHOS/NASIR/webapp/tempdoc/' 
            + refernceNo + "/"+ fileName + '" download="' + fileName + '"></a>'
           
            console.log(file);
        $('#exportXl').append(file);
        $("#tbExcelExport").bind('click', function() {
        });
        $('#tbExcelExport').simulateClick('click');*/

        $http.post('app/storageInvoice/checkFile?refernceNo=' + refernceNo + '&fileName=' + fileName).success(function(response) {

            if (response.success == true) {
//                $('#containerExport1').append('<div id="containerExport"></div>');
//                var file = '<a id="tbExcelExport" stype="display:none" href='response.filePath'' 
//                    + refernceNo + "/"+ fileName + '" download="' + fileName + '"></a>'
                    $('#containerExport1').append('<a id="tbExcelExport" stype="display:none" href="filePath/' +refernceNo+"/"+ fileName + '" class="control-label" download="' + fileName + '"></a>');  

                    
                    
//                    console.log(file);
//                $('#tbExcelExport').append(file);
        debugger;
        $("#tbExcelExport").bind('click', function() {
        });
        $('#tbExcelExport').simulateClick('click');
        logger.logSuccess("Exported successfully!");
            }else {
                logger.logError("error in download");

            }
    });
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
    
    
    
    
 // excel export
    $scope.excelReport=function(){


        $scope.storageInvoice.fromDate = $('#fromDate').val();
        $scope.storageInvoice.toDate = $('#toDate').val();
              
        var fromDate = $scope.storageInvoice.fromDate;
        var toDate = $scope.storageInvoice.toDate;
        var customer = $scope.storageInvoice.customer;
        
       
        if(fromDate != null && fromDate != undefined && fromDate != "" 
            && toDate != null && toDate != undefined && toDate != "" 
                || customer != null && customer != undefined && customer != ""){
            
        
            if(fromDate==null || fromDate==undefined || fromDate=="" 
                && toDate==null || toDate==undefined || toDate=="" ){
                
                if(customer != undefined && customer != ""){
                    $http.post('app/storageInvoice/generateExcel',$scope.storageInvoice).success(function(response) {
                        if(response.success==true){
                            logger.logSuccess("Exported Successfully!!"); 
                         }
                        $('#exportXlReport').append('<a id="tbExcelReportExport" stype="display:none" href="filePath/MiscInvoiceReport.xlsx" download="MiscInvoiceReport.xlsx"></a>');
                        $("#tbExcelReportExport").bind('click', function() {
                        });
                        $('#tbExcelReportExport').simulateClick('click');
                        

                 }).error(function(result) {
                     logger.logError("Error Please Try Again");
                 });
                }else{
                    logger.logError("Please select Customer");   
                }
            }else{
                if(fromDate != undefined && fromDate != ''){
                    if(toDate != undefined && toDate != ''){
                
                $http.post('app/storageInvoice/generateExcel',$scope.storageInvoice).success(function(response) {
                    if(response.success==true){
                        logger.logSuccess("Exported Successfully!!"); 
                     }
                    
                    $('#exportXlReport').append('<a id="tbExcelReportExport" stype="display:none" href="filePath/MiscInvoiceReport.xlsx" download="MiscInvoiceReport.xlsx"></a>');
                    $("#tbExcelReportExport").bind('click', function() {
                    });
                    $('#tbExcelReportExport').simulateClick('click');

             }).error(function(result) {
                 logger.logError("Error Please Try Again");
             });
                    }else{
                        logger.logError("Please select To Date"); 
                    }
                }else{
                    logger.logError("Please select From Date"); 
                }
            }
                
            }else{
                logger.logError("Please select Date Range or Customer");   
            }
    

                
       /* if(fromDate != undefined && fromDate != ''){
            if(toDate != undefined && toDate != ''){
                if(fromDate == null && fromDate == undefined && fromDate == '' 
                    && toDate == null && toDate == undefined && toDate == '' ){
                
                    
             $http.post('app/storageInvoice/generateExcel',$scope.storageInvoice).success(function(response) {
                      
                $('#exportXlReport').append('<a id="tbExcelReportExport" stype="display:none" href="filePath/MiscInvoiceReport.xlsx" download="MiscInvoiceReport.xlsx"></a>');
                $("#tbExcelReportExport").bind('click', function() {
                });
                $('#tbExcelReportExport').simulateClick('click');

         }).error(function(result) {
             logger.logError("Error Please Try Again");
         });
            }else{
                logger.logError("Please select Customer");       
            }
                }
            }else{
            logger.logError("Please select To Date");       
        }
        }else{
        logger.logError("Please select From Date");       
    }
        }else{
        logger.logError("Please select Date Range or Customer");       
    }*/
        
        
             $.fn.simulateClick = function() {   return this.each(function() {
                     if ('createEvent' in document) {
                         var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                         evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                          this.dispatchEvent(evt);
                      } else {
                         this.click(); // IE
                     }
                 });
             }

        

}
    
    
    // excel export2
    $scope.excelExport=function(){


        $scope.storageInvoice.frDate = $('#frDate').val();
        $scope.storageInvoice.tDate = $('#tDate').val();
              
        var fromDate = $scope.storageInvoice.frDate;
        var toDate = $scope.storageInvoice.tDate;
        var customer = $scope.storageInvoice.customerName;
        
        if(fromDate != null && fromDate != undefined && fromDate != "" 
            && toDate != null && toDate != undefined && toDate != "" 
                || customer != null && customer != undefined && customer != ""){
        
       // if(fromDate != undefined && fromDate != ''){
           // if(toDate != undefined && toDate != ''){
               // if(customer != undefined && customer != ''){
                    
             $http.post('app/storageInvoice/generateExcelExport',$scope.storageInvoice).success(function(response) {
                      
                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/SummaryOfOutboundCarrier.xlsx" download="SummaryOfOutboundCarrier.xlsx"></a>');
                $("#tbExcelExport").bind('click', function() {
                });
                $('#tbExcelExport').simulateClick('click');

         }).error(function(result) {
             logger.logError("Error Please Try Again");
         });
           /* }else{
                logger.logError("Please select Customer");       
            }*/
        /*}else{
            logger.logError("Please select To Date");       
        }*/
   /* }else{
        logger.logError("Please select From Date");       
    }*/
    }else{
        logger.logError("Please select Date Range or Customer"); 
    }
        
        
             $.fn.simulateClick = function() {   return this.each(function() {
                     if ('createEvent' in document) {
                         var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                         evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                          this.dispatchEvent(evt);
                      } else {
                         this.click(); // IE
                     }
                 });
             }

        

}
    
    



    //aro//
    
 // insert via pdf
    $scope.fileUpload = function() {
        var invoice = $scope.storageInvoice.invoice;
        var rotation = $scope.storageInvoice.rotation;
       var linecode = $scope.storageInvoice.linecode;
        if(invoice != '' && invoice != null && invoice != undefined){
            if(rotation != '' && rotation != null && rotation != undefined){
               if(linecode != '' && linecode != null && linecode != undefined){
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });
            }else{
                logger.logError("Please Select Line Code!!");
            }
        }else{
            logger.logError("Please Enter Rotation No!!");
        }
        }else{
            logger.logError("Please Enter Port Invoice No!!");
        }
        
    };

    $rootScope.uploadFile = function(element) {

        //console.log("pdf file");
        $scope.pdffile = element.files[0];
        console.log($scope.pdffile);
    };

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

    $rootScope.uploadMaterialIssueRecord = function() {
        ngDialog.close();
        var pdffile = $scope.pdffile;
        if (pdffile != null || pdffile != undefined) {
            var fileExtension = pdffile.name;
            var fName = [];
            fName = fileExtension.split(".");
            for (var i = 0; i < fName.length; i++) {
                if (fName[i] == "pdf") {
                    var pdfCheck = fName[1];
                    if (pdfCheck == "pdf") {
                        var frmData = new FormData();
                        frmData.append("file", pdffile);
                        debugger
                        frmData.append("invoice", $scope.storageInvoice.invoice);
                        frmData.append("rotation", $scope.storageInvoice.rotation);
                        frmData.append("linecode", $scope.storageInvoice.linecode);
                        //var invoice = $scope.storageInvoice.invoice;
                       // var rotation = $scope.storageInvoice.rotation;
                        $.ajax({
                            type : "POST",
                            url : "app/storageInvoice/uploadpdffile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                                console.log("result");
                                console.log(result);
                                if (result.success) {
                                    logger.logSuccess("File Uploaded Successfully");
                                    if (result.success) {
                                       $('#exportdown').remove();                                     
                                        /*$('#excel').append('<a id="exportdown" stype="display:none" href="filePath/' + result.filename + '.xls"  class="control-label" download="' + result.filename + '.xls"> </a>');*/
                                        $("#exportdown").bind('click', function() {
                                        });
                                        $('#exportdown').simulateClick('click');
                                        logger.logSuccess("Exported successfully!");
                                        //ngDialog.close();
                                        $state.go('app.finance.invoice.storageInvoice');

                                        
                                        /*
                                        $('#excel').append('<div id="exportXl"></div>');
                                        var file = '<a id="tbExcelExport" stype="display:none" href="tempdoc/' + result.filename + '.xls" download="' + result.filename + '.xls"></a>'

                                        $('#exportXl').append(file);
                                        $("#tbExcelExport").bind('click', function() {
                                        });
                                        $('#tbExcelExport').simulateClick('click');
                                        //console.log(exportFilesPath);
                                        console.log(result.fileName);*/

                                    } else {
                                        logger.logError("Failed to export");
                                    }

                                } else {
                                    var invoice = result.invoice;
                                    logger.logError("The Invoice   "+invoice+"   already Uploaded!!");
                                   // var value = result.message;

                                  //  $scope.callDialog($scope, value, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope);

                                }

                            }

                        });
                    } else {
                        logger.logError("Please choose .pdf file!!")
                    }
                }

            }
        } else {
            logger.logError("Please choose the DPW Port Invoice!!")
        }

    };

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
    
    //arock//
    
    
    //STORAGE START//
    $scope.storagediscr=function(){
        $http.post('app/storageInvoice/storagediscr').success(function(data) {
            if(data.success==true){
                logger.logSuccess("Downloaded Storage Invoice Discrepancy Report.");    
            }else{
                logger.logError("Error Please Try Again");
                if(data.message != null || data.message!=undefined || data.message!=""){
                    logger.logError(data.message);
                    $("#alertExportt").bind('click', function() {

                    });
                    $('#alertExportt').simulateClick('click');
                }
            }
        }).error(function(data) {
            logger.logError("Error Please try again");
        });
    }
    
    //STORAGE END//
    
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
    
 // separte inv storage cntr discrepancy report start//
    $scope.sepDiscReport=function(){
        
        var invoice1 = $scope.storageInvoice.invoice1;
        var rotation1 = $scope.storageInvoice.rotation1;
       var linecode1 = $scope.storageInvoice.linecode1;
       if(invoice1 != '' && invoice1 != null && invoice1 != undefined){
            if(rotation1 != '' && rotation1 != null && rotation1 != undefined){
               if(linecode1 != '' && linecode1 != null && linecode1 != undefined){
                    $http.post('app/storageInvoice/sepDiscReport',$scope.storageInvoice).success(function(response) {
                        if(response.success==true){
                            logger.logSuccess("Exported Successfully!!"); 
                         }
                        /*$('#exportXlReport').append('<a id="tbExcelReportExport" stype="display:none" href="filePath/MiscInvoiceReport.xlsx" download="MiscInvoiceReport.xlsx"></a>');*/
                        $("#alertExportt1").bind('click', function() {
                        });
                        $('#alertExportt1').simulateClick('click');
                        

                 }).error(function(result) {
                     logger.logError("Error Please Try Again");
                 });
               }else{
                   logger.logError("Please Select Line Code!!");
               }
           }else{
               logger.logError("Please Enter Rotation No!!");
           }
           }else{
               logger.logError("Please Enter Port Invoice No!!");
           }
    $.fn.simulateClick = function() {   return this.each(function() {
                     if ('createEvent' in document) {
                         var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                         evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                          this.dispatchEvent(evt);
                      } else {
                         this.click(); // IE
                     }
                 });
             }

      // separte inv storage cntr discrepancy report end//  
    }
});

