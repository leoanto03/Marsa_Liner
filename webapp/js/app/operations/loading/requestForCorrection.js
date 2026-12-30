'use strict';
app.controller('requestForCorrectionCtrl', function($scope, $stateParams, $filter, $rootScope, $http, $location,$controller, logger, utilsService, $state, sharedProperties, $window, ngDialog) {
    $scope.correction = [];
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.excelBean = [];
    $scope.displayedCollection = [];
    $scope.companyList=[];
    $scope.deptList=[];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }
    $scope.loadingSummary = {
        fromDate : '',
        toDate : '',
        requestCorr : '',
        vesselId : '',
        voyageNo : '',
        pol : '',
        pod : '',
        status : 'B',
        companyCode :'',
        correctionId : '',
        formCode : '',
    }

    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];

    // Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.defaultvesselist = data.vesselList;
    });
    
    $http.get('app/commonUtility/getSectorCompany').success(function(data) {
        $scope.companyList = data;
    });
    
    $http.get('app/commonUtility/getDepartmentList').success(function(data) {
        $scope.deptList = data;
    });
    
    
    $scope.getAllPol = function(){
        if($scope.loadingSummary.vesselId==""){
            $http.post('app/loadingSummary/getAllPol', formCode).success(function(response) {
                $scope.polList = response.listPolList;
            });
        }else{
            $scope.polList = [];
        }
    };
    
    $scope.$watch('loadingSummary.voyageNo', function(newValue, oldValue) {
        $scope.portList = [];
        if (newValue != '') {
            $scope.FetchPort($scope.loadingSummary.voyageNo);
        } else {
            $scope.polList = [];
        }
    });
    
    $scope.$watch('loadingSummary.vesselId', function(newValue, oldValue) {
        $scope.loadingSummary.voyageNo = '';
        $scope.voyageList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.loadingSummary.vesselId);
            $scope.polList = [];
            $scope.loadingSummary.pol='';
        } else {
            $scope.getAllPol();
        }
    });

    $scope.onChangeVessel = function(vesselId) {
        /*$http.get('app/loadingSummary/getVoyageList?vesselId='+vesselId+'&formCode='+formCode).success(function(data) {
            $scope.voyageList = data.voyageList;
        });*/
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
        });
    };

    //Get Pol dropDown 
    $scope.FetchPort = function(voyageNo) {
        $http.post('booking/summary/pol', voyageNo).success(function(data) {
            $scope.hansonpol = [];
            angular.forEach(data.polList, function(value, key) {
                $scope.hansonpol.push(value.id);
            });
            $scope.polList = angular.copy($scope.hansonpol);
        });
        $http.post('booking/summary/pod', voyageNo).success(function(data) {
            $scope.hansonpod = [];
            angular.forEach(data.podList, function(value, key) {
                $scope.hansonpod.push(value.id);
            });
            $scope.podList = angular.copy($scope.hansonpod);
        });
    };
    $scope.requestForCorrection = function(loadingSummary) {
        $scope.loadingSummary = loadingSummary;
        $scope.loadingSummary.reference = formCode;
        var polTemp='';
        var podTemp='';
        if ($scope.loadingSummary.pol != null && $scope.loadingSummary.pol != undefined) {
            polTemp=angular.copy($scope.loadingSummary.pol);
            if ($scope.loadingSummary.pol.indexOf("-") != -1) {
                var portArr = $scope.loadingSummary.pol.split("-");
                $scope.loadingSummary.pol = portArr[1];
            }
        }
        if ($scope.loadingSummary.pod != null && $scope.loadingSummary.pod != undefined) {
            podTemp=angular.copy($scope.loadingSummary.pod);
            if ($scope.loadingSummary.pod.indexOf("-") != -1) {
                var portArr = $scope.loadingSummary.pod.split("-");
                $scope.loadingSummary.pod = portArr[1];
            }
        }
        $http.post('app/loadingSummary/requestForCorrection', $scope.loadingSummary).success(function(result) {
            $scope.correction = result.getcorrectionList;
            $scope.loadingSummary.pol = angular.copy(polTemp);
            $scope.loadingSummary.pod = angular.copy(podTemp);
        }).error(function(data) {
        });
    }
    //excel export 
    $scope.excel = function() {
        var objWholeData = {
            'lforexcel' : $scope.correction,
        }
        $http.post("app/loadingSummary/generateExcel", $scope.loadingSummary).success(function(response) {
            $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/CorrectionAdviceDetail.xlsx" download="CorrectionAdviceDetail.xlsx"></a>');
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');
            $scope.requestForCorrection($scope.loadingSummary);
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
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
    };
    
     $scope.clickMail = function(invoiceNo) {

        // ngDialog.close();
        ngDialog.open({
            template : 'caApprovedMail',
            scope : $scope,
            controller : $controller('MailCtrl', {
                $scope : $scope,
                data : {
                    "invoice" : invoiceNo
                }
            /* selectedDropDown:selection */
            })
        });
    };
    
    $scope.excelDetail = function() {

        $http.post('app/loadingSummary/correctionExcel', $scope.loadingSummary).success(function(response) {
            $('#exportDtlxl').append('<a id="excelExport" stype="display:none" href="filePath/CorrectionAdvice.xlsx" download="CorrectionAdvice.xlsx"></a>');
            $("#excelExport").bind('click', function() {
            });
            $('#excelExport').simulateClick('click');
            $scope.requestForCorrection($scope.loadingSummary);
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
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
    };
    $scope.loadSubList=function(rowIndex){
        if(!$scope.correction[rowIndex].isSubList){
                $scope.correction[rowIndex].isSubList=true;
        }else{
            $scope.correction[rowIndex].isSubList=false;
        }
        
      };
      
     /*$scope.downloadNewFile = function(id,path,filepath,filename) {
        $window.open(path+"/"+filepath+"/"+filename, 'MARSALINER', 'height=700,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }*/
    $scope.downloadNewFile = function(id,path,filepath,filename) {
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
    
});
app.controller('MailCtrl', function($scope, $http, ngDialog, logger, data) {
    console.log(data.invoice);
    $scope.SendConfirm = function() {
        $http.get('app/loadingSummary/sendCorrectionApprovedMailManual?caNumber=' + data.invoice).success(function(data) {
            if (data == true) {
                logger.logSuccess("Mail Sent Successfully!");
                /*
                 * $scope.rowCollection =
                 * $scope.rowCollection.filter(function(obj) { return
                 * obj.voucherNo !== sInvoiceNo; });
                 */
                ngDialog.close();
            } else {
                logger.logError("Mail Not Sent!");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };
    
    

});
