app.controller('RateCheckListCtrl', function(
        $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout, $window,$localStorage, QuotationService) {



    $scope.quotation = [];
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.mlomaster = [];
    $scope.quotation = {
        quotationNo : '',
        mloshtname : '',
        validFrom : '',
        pod : '',
        pol : '',
        mlo : '',
        validTo : '',
        payerList:[],
        payerCode : '',
        poliso : '',
        podiso : '',
        isactive:true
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
    $scope.downloadFile = function() {
        $("#tbPdfExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbPdfExport').simulateClick('click');
    }
    
    $scope.downloadbulkFile=function(){
        $("#tbbulkExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbbulkExport').simulateClick('click');
    }

    $scope.openFileModal = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'quotationfileupload',
                scope : $scope
            });
        }

    }

    $scope.openBulkFileModal = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'quotationbulkfileupload',
                scope : $scope
            });
        }

    }

    $scope.sendMail = function(QuotationNo) {
        
        if(QuotationNo.indexOf('QT') == -1){
            $http.post('app/Quotation/sendMail', QuotationNo).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess("Mail sent Successfully");
                } else {
                    logger.logError("Unable to sent mail");
                }
            }).error(function(data) {
                logger.logError("Unable to sent mail");
            });
        }else{

            $http.post('app/TransQuotSel/sendMail', QuotationNo).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess("Mail sent Successfully");
                } else {
                    logger.logError("Unable to sent mail");
                }
            }).error(function(data) {
                logger.logError("Unable to sent mail");
            });

        
        }
        
    

    }

    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];      
    }
    $rootScope.uploadQuotaionFileUpload = function() {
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
                    url : "app/Quotation/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                                              if (result.success) {
                            logger.logSuccess(result.message);
                            $scope.getTranslationList();
                        
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }

    $rootScope.uploadbulkQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];      
    }
    $rootScope.uploadBulkQuotaionFileUpload = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i].toUpperCase() == "XLS" || fName[i].toUpperCase() == "XLSX") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/bulkuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $("#tbResultExport").bind('click', function() {
                           

                      });
                      $('#tbResultExport').simulateClick('click');

                        if (result.success) {
                            logger.logSuccess(result.message);
                            $scope.getTranslationList();
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
    };
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate: "01/01/2015"
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate: "01/01/2015"
    })
    /*  $('#validFrom').datetimepicker({
          format : 'DD/MM/YYYY',
          pickTime : false,
          minDate: "01/01/2015"
      });
    $('#validTo').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate: "01/01/2015"
    });*/

   
 
  
    $scope.getTranslationListUtil = function() {
        var url = 'app/Quotation/rateCheck';
        $http.post(url,$scope.quotation).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lQuotationBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lQuotationBean);

        }
    };
    $scope.getTranslationListUtil();
    $scope.getDropdownvalue = function() {
        $scope.companydetails = {};
        $http.get('app/commonUtility/companyName').success(function(datas) {
            $scope.companydetails = datas;

        }).error(function(datas) {
        });
        $scope.mloList = [];        
        $scope.payerList = [];
        $scope.port =[];
        $scope.sectorList =[]
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;
        }).error(function(data) {
        });
        
        $http.get('app/customerRateRequest/polport').success(function(datas) {
            $scope.polPort = datas.commonUtilityBean;

        }).error(function(data) {

        });
        
        $http.get('app/TransQuotSel/getPort').success(function(datas) {
            $scope.port = datas;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });
        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
        }).error(function(data) {

        });
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
      
    }
    $scope.getDropdownvalue();
$scope.clearData=function(obj,name){
    $scope.quotation[name]='';
    $('#'+obj).find('input').focus();
 
} 
 
 
    $scope.resetData = function() {
        $scope.quotation = {            
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            mlo : '',
            poliso : '',
            podiso : '',
            validTo : '',
            payerCode : '',
            sector:''
                
        };
        $scope.getTranslationList();
        
    }
    
  
    $scope.search = function(quotation) {
        debugger;
        console.log(quotation);
        $scope.searchObject = {
            quotationNo : '',
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            poliso : '',
            podiso : '',
            mlo : '',
            validTo : '',
            payerCode : '',            
            sector:''
        };

        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();

        $scope.rowCollection = [];
        
        if (quotation.sector != '' && quotation.sector != null)
            $scope.searchObject.sector = quotation.sector;
        
        if (quotation.payerCode != '' && quotation.payerCode != null)
            $scope.searchObject.payerCode = quotation.payerCode;
        
        if (quotation.mloshtname != '' && quotation.mloshtname != null)
            $scope.searchObject.mloshtname = quotation.mloshtname;
      
           if (quotation.pod != '' && quotation.pod != null)
            $scope.searchObject.pod = quotation.pod;

        if (quotation.pol != '' && quotation.pol != null)
            $scope.searchObject.pol = quotation.pol;

        
        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
        
        if (quotation.poliso != '' && quotation.poliso != null)
            $scope.searchObject.poliso = quotation.poliso
        if (quotation.podiso != '' && quotation.podiso != null)
            $scope.searchObject.podiso = quotation.podiso
         
        
        $scope.searchObject.isactive=$scope.quotation.isactive;
        QuotationService.setObject(quotation);
        console.log($scope.searchObject);
        $scope.rowCollection=[];
        $http.post('app/Quotation/rateCheck', $scope.searchObject).success(function(data) {
            if (data.success == true) {
                
                if(data.lQuotationBean.length>0){
                $scope.pushTranslationListUtil(data);
                }
                else{
                    
                    logger.logError("No Record Found !");
                    
                }
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.view = function(quotationNo) {

        if (quotationNo.indexOf('QT') == -1) {
            $location.path("/ratecheck/view/" + quotationNo);
        } else {
            $location.path("/transhratecheck/view/" + quotationNo);
        }

    }
    $scope.getTranslationList = function() {
        console.log('inside');
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        var start = new Date().getTime();
        var url = 'app/Quotation/rateCheck';
        $http.post(url,$scope.quotation).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        console.log($scope.quotation);
    };


   
  
   
    


});


