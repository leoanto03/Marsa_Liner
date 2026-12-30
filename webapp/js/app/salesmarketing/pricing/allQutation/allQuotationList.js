app.controller('allQuotationListCtrl', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller,QuotationService) {     
    $scope.quotation = {
            quotationNo : '',
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            validTo : '', 
            poliso : '',
            podiso : '',         
            termsofshipment:''
        };
    $scope.termsofshipmentList=[];
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FI/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "TK/CY";
        data["text"] = "TK/CY";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "HK/TK";
        data["text"] = "HK/TK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "TK/HK";
        data["text"] = "TK/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "HK/HK";
        data["text"] = "HK/HK";
        $scope.termsofshipmentList.push(data);

    }
    $scope.getTermsOfShipment();
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    
    
    $('#quotationNo').selectivity({
        ajax : {
            url : 'app/AllQuotation/getQuotation',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        quotation : term,
                        page : 1 + Math.floor(offset / 30)
                    };
                } else {

                }

            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                return {
                    results : data.lQuotationBean,
                    more : (offset + data.lQuotationBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
            }
        }
    });

    $('#quotationNo').on('selectivity-selected', function(obj) {
        $scope.quotation.quotationNo = obj.id;
    });
    $('#quotationNo').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.quotation.quotationNo = '';
        }
    });
    
    $scope.clearData = function(obj, name) {
        $scope.quotation[name] = '';
        $('#' + obj).find('input').focus();

    }
    $scope.resetData = function() {
        $scope.quotation = {
            quotationNo : '',
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            mlo : '',
            validTo : '',
            payerCode : '',
            isactive : true,
            poliso : '',
            podiso : '',
            sectorcompany:'',
            verify:'',
            validCreated : '',
            termsofshipment:'',
            sector:''
        };
        $scope.cleardata('pol_id');
        $scope.cleardata('pod_id');
        $scope.cleardata('poliso_id');
        $scope.cleardata('podiso_id');
        $scope.cleardata('sector_id');
        $scope.cleardata('mloshortname_id');
        $scope.pol='';
        $scope.pod='';
        $scope.poliso='';
        $scope.podiso='';
        $scope.mloshtname='';
        $scope.sector='';
        $scope.searchObject = {
                quotationNo : '',
                mloshtname : '',
                validFrom : '',
                pod : '',
                pol : '',
                mlo : '',
                validTo : '',
                payerCode : '',
                isactive : true,
                poliso : '',
                podiso : '',
                sectorcompany:'',
                verifyflag:'',
                validCreated : '',
                termsofshipment:'',
                sector:''
            };
        $http.post('app/AllQuotation/searchQuoation', $scope.searchObject).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        QuotationService.setObject($scope.quotation);
    }
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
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
            mlo : '',
            validTo : '',
            payerCode : '',
            isactive : true,
            poliso : '',
            podiso : '',
            sectorcompany:'',
            verifyflag:'',
            validCreated : '',
            termsofshipment:'',
            sector:''
        };

//        quotation.validFrom = $('#validFrom').val();
//        quotation.validTo = $('#validTo').val();
        quotation.validCreated = $('#validCreated').val();
        $scope.rowCollection = [];
       

        if ($("#quotationNo .selectivity-single-select-input").val() == '') {
            $scope.searchObject.quotationNo = '';
        } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
            $scope.searchObject.quotationNo = quotation.quotationNo;
       
        
        $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
        $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
        $scope.searchObject.poliso =$scope.checkundefined($scope.poliso)?'':$scope.poliso.join("','");
        $scope.searchObject.podiso =$scope.checkundefined($scope.podiso)?'':$scope.podiso.join("','");
        $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
        $scope.searchObject.termsofshipment = quotation.termsofshipment;
        
        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
       
        /*if (quotation.poliso != '' && quotation.poliso != null)
            $scope.searchObject.poliso = quotation.poliso
        if (quotation.podiso != '' && quotation.podiso != null)
            $scope.searchObject.podiso = quotation.podiso*/
             
         QuotationService.setObject($scope.searchObject);
        console.log($scope.searchObject);
        $scope.rowCollection = [];
        $http.post('app/AllQuotation/searchQuoation', $scope.searchObject).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lQuotationBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lQuotationBean);

        }
    };
    $scope.generateSel('mloshortname_id');
    $scope.generateSel('pol_id');
    $scope.generateSel('pod_id');
    $scope.generateSel('poliso_id');
    $scope.generateSel('podiso_id');
    $scope.getDropdownvalue = function() {

        $scope.mloList = [];
         $scope.port = [];
     
        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
            $scope.cleardata('poliso_id');
            $scope.cleardata('podiso_id');
        }).error(function(data) {

        });
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
            $scope.cleardata('mloshortname_id');
            $http.get('app/TransQuotSel/getPort').success(function(datas) {
                $scope.port = datas;
                $scope.cleardata('pol_id');
                $scope.cleardata('pod_id');
      
       
        }).error(function(data) {

        });
    
          
        }).error(function(data) {

        });
        $scope.searchObject = {
                quotationNo : '',
                mloshtname : '',
                validFrom : '',
                pod : '',
                pol : '',
                mlo : '',
                validTo : '',
                payerCode : '',
                isactive : true,
                poliso : '',
                podiso : '',
                sectorcompany:'',
                verifyflag:'',
                validCreated : '',
                termsofshipment:'',
                sector:''
            };
        $scope.rowCollection=[];
        $http.post('app/AllQuotation/searchQuoation', $scope.searchObject).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
     }
    $scope.getDropdownvalue();
    
    $scope.view = function(quotationNo) {
        $location.path("/quotratereqview/view/" + quotationNo);
       

   }
    
    
    //excel export
    $scope.exportExcel = function(){

    $http.post('app/AllQuotation/ExportExcel', $scope.searchObject).success(function(response) {
        if(response){
            debugger;
            $("#quotationExport").bind('click', function() {
            });
            $('#quotationExport').simulateClick('click');
            logger.logSuccess("Exported successfully!");
        }else{
            logger.logError("Failed to export");
        }
        
    }).error(function(response) {
        logger.logError("Error Please Try Again");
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




//excel export -green
$scope.excelexport = function(){

$http.post('app/AllQuotation/excelexport', $scope.searchObject).success(function(response) {
    if(response){
        debugger;
        $("#quotationExportnew").bind('click', function() {
        });
        $('#quotationExportnew').simulateClick('click');
        logger.logSuccess("Exported successfully!");
    }else{
        logger.logError("Failed to export");
    }
    
}).error(function(response) {
    logger.logError("Error Please Try Again");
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


});
app.controller('allQuotationViewCtrl', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller,QuotationService) {
    var quotation = $stateParams.quotationNo;
    $scope.lQuotationobj = [];
    $scope.lTransQuotobj=[];
    $scope.type='';
    $scope.cancel = function() {
        $location.path("/quotratereqview/list");

    };
    if (quotation.indexOf('QO') != -1) {
        $http.post('app/Quotation/getQuotationDetails', quotation).success(function(data) {
            console.log(data);
            $scope.lQuotationobj = data.lQuotationBean;

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.type='QO';
    }else if (quotation.indexOf('QT') != -1) {
        $http.post('app/TransQuotSel/getQuotationDetails',
                quotation).success(function(data) {
                     console.log(data);
                        $scope.lTransQuotobj=data.lTransQuotBean;
                  }).error(function(data) { 
                      logger.logError("Error Please Try Again");
                  });
        $scope.type='QT';
    }else if (quotation.indexOf('RRT') != -1) {
        $scope.lTransQuotobj=[];
        $http.post('app/transCustrateReq/view',
                quotation).success(function(data) {
                     console.log(data);
                        $scope.lTransQuotobj=data.lTransQuotBean;
                  }).error(function(data) { 
                      logger.logError("Error Please Try Again");
                  });
        $scope.type='CRRT';
    } else {
        $http.post('app/customerRateRequest/getQuotationDetails', quotation).success(function(data) {
            console.log(data);
            $scope.lQuotationobj = data.lQuotationBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.type='CRR';
    }


    $http.post('app/dashboard/getUserObj').success(function(datas){
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
        
    }).error(function(datas) {
    });
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport"+id).bind('click', function() {
            //  alert('clicked');

        });
        $("#tbnewExport"+id).simulateClick('click');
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