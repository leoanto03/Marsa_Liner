'use strict';
app.controller('directmiscInvoiceCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog,$timeout, 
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
    
    $scope.miscInvoice = {
            pic : '',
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
        var url = 'app/directmiscInvoice/list'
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
    $scope.picList = [{id:'Customer Request',text:'Customer Request'},
                      {id:'Operations',text:'Operations'},
                      {id:'Trade',text:'Trade'},
                      {id:'Agent',text:'Agent'},
                      {id:'Customer Service',text:'Customer Service'}
    ];
  $scope.clearData=function(obj){
          if(obj=='MLO'){
            $scope.quotation.mloshtname='';
            $('#mloshortname_id .selectivityId').click();
        }
    }
  $scope.deleteRow = function(subGroupAcctCode, index) {
      ngDialog.openConfirm().then(function() {
          var myURL = 'app/miscInvoice/delete';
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
    $http.get('app/directmiscInvoice/getActivityTypeList').success(function(datas) {
        $scope.activityTypeList = datas;           
    }).error(function(data) {
    });
    
    
 // get reference no list
    $scope.referenceList = [];
    $http.get('app/directmiscInvoice/getReferenceNo').success(function(datas) {
        $scope.referenceList = datas;           
    }).error(function(data) {
    });
    

    $scope.uploadall=function(){
        
  /*      if($scope.miscInvoice.pic == "" && $scope.miscInvoice.pic != null  && $scope.miscInvoice.pic !== undefined)   
            logger.logError("Please select  PIC");*/
        if($scope.miscInvoice.mloshtname=="" && $scope.miscInvoice.mloshtname != null && $scope.miscInvoice.mloshtname !== undefined)  
            logger.logError("Please select Customer!");
        else if($scope.miscInvoice.activityType=="" && $scope.miscInvoice.activityType != null && $scope.miscInvoice.activityType !== undefined)  
            logger.logError("Please select Activity Type!");    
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
    }
    
    $scope.closeThisDialogall=function(){
        ngDialog.close();
    }
    $rootScope.uploadFileall = function(element) {
        $scope.excelfile = element.files[0];
    }
    $rootScope.uploadcontainerall = function() {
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
                    url : 'app/directmiscInvoice/uploadlistfile?mloshtname=' + $scope.miscInvoice.mloshtname + '&activityType=' + $scope.miscInvoice.activityType,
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
     }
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
			var frmData = new FormData();
			frmData.append("file", $scope.file);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.file);
							$scope.viewInvoiceHeader.files.push({
								filename: $scope.file.name,
								filepath: '',
								viewInvoiceHeader: ''
							});
							$scope.file
						}, 1000);

					}
				}
			});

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
    var referenceNo = $scope.miscInvoice.referenceNo;
    if(referenceNo != null && referenceNo != undefined && referenceNo != ''){
        
        if ($scope.files.length > 0) {

            angular.forEach($scope.files, function(files, index) {
                var frmData = new FormData();
                var referenceNo = $scope.miscInvoice.referenceNo;
                frmData.append("file", files);
                frmData.append("referenceNo", referenceNo);
                $.ajax({
                    type : "POST",
                    url : "app/directmiscInvoice/saveuploadfile",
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
        
        var fileName1=fileName.split("#").join("@");
        $http.post('app/directmiscInvoice/checkFile?refernceNo=' + refernceNo + '&fileName=' + fileName1).success(function(response) {

            if (response.success == true) {
//                $('#containerExport1').append('<div id="containerExport"></div>');
//                var file = '<a id="tbExcelExport" stype="display:none" href='response.filePath'' 
//                    + refernceNo + "/"+ fileName + '" download="' + fileName + '"></a>'
                    $('#containerExport1').append('<a id="tbExcelExport" stype="display:none" href="filePath/' +refernceNo+"/"+ fileName1 + '" class="control-label" download="' + fileName1 + '"></a>');  

                    
                    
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


        $scope.miscInvoice.fromDate = $('#fromDate').val();
        $scope.miscInvoice.toDate = $('#toDate').val();
              
        var fromDate = $scope.miscInvoice.fromDate;
        var toDate = $scope.miscInvoice.toDate;
        var customer = $scope.miscInvoice.customer;
        
       
        if(fromDate != null && fromDate != undefined && fromDate != "" 
            && toDate != null && toDate != undefined && toDate != "" 
                || customer != null && customer != undefined && customer != ""){
            
        
            if(fromDate==null || fromDate==undefined || fromDate=="" 
                && toDate==null || toDate==undefined || toDate=="" ){
                
                if(customer != undefined && customer != ""){
                    $http.post('app/miscInvoice/generateExcel',$scope.miscInvoice).success(function(response) {
                        if(response.success==true){
                            logger.logSuccess("Exported Successfully!!"); 
                         }
                        $('#exportXlReport').append('<a id="tbExcelReportExport" stype="display:none" href="filePath/DirectMiscInvoice.xlsx" download="DirectMiscInvoice.xlsx"></a>');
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
                
                $http.post('app/miscInvoice/generateExcel',$scope.miscInvoice).success(function(response) {
                    if(response.success==true){
                        logger.logSuccess("Exported Successfully!!"); 
                     }
                    
                    $('#exportXlReport').append('<a id="tbExcelReportExport" stype="display:none" href="filePath/DirectMiscInvoice.xlsx" download="DirectMiscInvoice.xlsx"></a>');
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
                
                    
             $http.post('app/miscInvoice/generateExcel',$scope.miscInvoice).success(function(response) {
                      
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


        $scope.miscInvoice.frDate = $('#frDate').val();
        $scope.miscInvoice.tDate = $('#tDate').val();
              
        var fromDate = $scope.miscInvoice.frDate;
        var toDate = $scope.miscInvoice.tDate;
        var customer = $scope.miscInvoice.customerName;
        
        if(fromDate != null && fromDate != undefined && fromDate != "" 
            && toDate != null && toDate != undefined && toDate != "" 
                || customer != null && customer != undefined && customer != ""){
        
       // if(fromDate != undefined && fromDate != ''){
           // if(toDate != undefined && toDate != ''){
               // if(customer != undefined && customer != ''){
                    
             $http.post('app/miscInvoice/generateExcelExport',$scope.miscInvoice).success(function(response) {
                      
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
    
    



    
});
