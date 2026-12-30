'use strict';

app.factory('QuotationRetriever', function($http, $q, $timeout) {
    var QuotationRetriever = new Object();

    QuotationRetriever.getQuotation = function(i) {
        var quotationdata = $q.defer();
        var quotation;
        $http.post('app/Quotation/getQuotation', i).success(function(data) {
            quotation = data.lQuotationBean;
            var list = [];
            angular.forEach(data.lQuotationBean, function(bean, idx) {
                list.push(bean.quotationNo);
            });
            $timeout(function() {
                quotationdata.resolve(list);
            }, 1000);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        return quotationdata.promise
    }

    return QuotationRetriever;
});

app.controller('PurchaseQuoteListCtrl', function($scope, $rootScope, $http, logger,$localStorage,$timeout, $log, ngDialog, $modal, $location, $filter, utilsService, $window, QuotationRetriever,$controller,$injector,sharedProperties,toaster) {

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
        vendor : '',
        validFrom : '',
        pod : '',
        pol : '',
        validTo : '',
        customer:'',
        isactive:true 
    };
    
    $scope.reset=function(){
        $('#quotationNo').selectivity('val','');
        $scope.quotation = {
                quotationNo : '',
                vendor : '',
                validFrom : '',
                pod : '',
                pol : '',
                validTo : '',
                customer:'',
                poliso:'',
                termsofshipment:'',
                podiso:'',
                sector:'',
                isactive:true
            };
        $scope.getTranslationList();
        $scope.cleardata('sector_id');
    }
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.sendMail = function(QuotationNo) {
        $http.post('app/PurchaseQuote/sendMail', QuotationNo).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess("Mail sent Successfully");
            } else {
                logger.logError("Unable to sent mail");
            }
        }).error(function(data) {
            logger.logError("Unable to sent mail");
        });

    }
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
    })
    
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

    $scope.openBulkFileModal = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'purquotbulkfileupload',
                scope : $scope
            });
        }

    }
    $rootScope.uploadbulkQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $scope.downloadbulkFile=function(){
        $("#tbbulkExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbbulkExport').simulateClick('click');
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
                    url : "app/PurchaseQuote/bulkuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $("#tbResultExport").bind('click', function() {
                           

                      });
                      $('#tbResultExport').simulateClick('click');

                        if (result.success == true) {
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
    $scope.excelexport=function(){
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="PurchaseQuote"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        $scope.quotation.filename="PurchaseQuote"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $scope.searchObject = {
                quotationNo : '',
                validFrom : '',
                pod : '',
                pol : '',
                validTo : '',
                vendor:'',
                customer:'',
                poliso:'',
                termsofshipment:'',
                podiso:'',
                sector:'',
                isactive:true
            };
        $scope.searchObject.filename=$scope.quotation.filename;
       
        
            $scope.searchObject.isactive=quotation.isactive;
            
            if ( $scope.quotation.sector != '' &&  $scope.quotation.sector != null)
            $scope.searchObject.sector =$scope.checkundefined( $scope.quotation.sector)?'': $scope.quotation.sector.join("','");

            if ( $scope.quotation.quotationNo != '' &&  $scope.quotation.quotationNo != null)
                $scope.searchObject.quotationNo =  $scope.quotation.quotationNo;

            if ( $scope.quotation.pod != '' &&  $scope.quotation.pod != null)
                $scope.searchObject.pod =  $scope.quotation.pod;

            if ( $scope.quotation.pol != '' &&  $scope.quotation.pol != null)
                $scope.searchObject.pol =  $scope.quotation.pol;
            
            if ( $scope.quotation.vendor != '' &&  $scope.quotation.vendor != null)
                $scope.searchObject.vendor =  $scope.quotation.vendor;
            
            if ( $scope.quotation.customer != '' &&  $scope.quotation.customer != null)
                $scope.searchObject.customer =  $scope.quotation.customer;

            if ( $scope.quotation.poliso != '' &&  $scope.quotation.poliso != null)
                $scope.searchObject.poliso = quotation.poliso
            if ( $scope.quotation.podiso != '' &&  $scope.quotation.podiso != null)
                $scope.searchObject.podiso =  $scope.quotation.podiso

            if ( $scope.quotation.termsofshipment != '' &&  $scope.quotation.termsofshipment != null)
                $scope.searchObject.termsofshipment =  $scope.quotation.termsofshipment;
            
            $scope.searchObject.validFrom = $('#validFrom').val();
            $scope.searchObject.validTo = $('#validTo').val();
            
        $http.post('app/PurchaseQuote/excelexport', $scope.searchObject).success(function(data) {
            

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    $('#quotationNo').selectivity({
        ajax : {
            url : 'app/PurchaseQuote/getQuotation',
            dataType : 'json',
            minimumInputLength : 3,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    quotation : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text,
                    mloName : item.mloName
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
                return (

                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'

                );
            }
        }
    });

    $('#quotationNo').on('selectivity-selected', function(obj) {
        $scope.quotation.quotationNo = obj.id;
        $scope.quotation.mlo = obj.item.mloName;
        
    }).find(':text').blur(function() {
        var value = $(this).val();
        if (value.length == 0) {
            $scope.quotation.quotationNo = '';
            $scope.quotation.mlo = '';
            
        }
    });

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;
    }
    
    $scope.getTranslationListUtil = function(limit, offset) {
        var url = 'app/PurchaseQuote/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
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

    
    $scope.search = function(quotation) {
        $scope.searchObject = {
            quotationNo : '',
            validFrom : '',
            pod : '',
            pol : '',
            validTo : '',
            vendor:'',
            customer:'',
            poliso:'',
            termsofshipment:'',
            podiso:'',
            sector:'',
            isactive:true
        };

        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();

        $scope.rowCollection = [];
        
        $scope.searchObject.isactive=quotation.isactive;
        
        if (quotation.sector != '' && quotation.sector != null)
        $scope.searchObject.sector =$scope.checkundefined(quotation.sector)?'':quotation.sector.join("','");

        if (quotation.quotationNo != '' && quotation.quotationNo != null)
            $scope.searchObject.quotationNo = quotation.quotationNo;

        if (quotation.pod != '' && quotation.pod != null)
            $scope.searchObject.pod = quotation.pod;

        if (quotation.pol != '' && quotation.pol != null)
            $scope.searchObject.pol = quotation.pol;
        
        if (quotation.vendor != '' && quotation.vendor != null)
            $scope.searchObject.vendor = quotation.vendor;
        
        if (quotation.customer != '' && quotation.customer != null)
            $scope.searchObject.customer = quotation.customer;

		if (quotation.poliso != '' && quotation.poliso != null)
			$scope.searchObject.poliso = quotation.poliso
		if (quotation.podiso != '' && quotation.podiso != null)
			$scope.searchObject.podiso = quotation.podiso

		if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
			$scope.searchObject.termsofshipment = quotation.termsofshipment;
        
        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
            

        console.log($scope.searchObject);
        $http.post('app/PurchaseQuote/searchQuoation', $scope.searchObject).success(function(data) {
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

    $scope.getTranslationList = function() {
        console.log('inside');
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        var start = new Date().getTime();
        var url = 'app/PurchaseQuote/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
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

    

    

    /** ********Add,Edit and Delete******** */

    $scope.deleteRow = function(quotationNo, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/PurchaseQuote/deleteQuotation';
            $http({
                url : myURL,
                data : quotationNo,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.result=[];
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.quotationNo != quotationNo) {
                            $scope.result.push(row);
                        }

                    });
                    $scope.rowCollection=$scope.result;
                    logger.logSuccess("Quotation Deleted Successfully");
                } else {
                    logger.logError("Error in Delete Quotation!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Quotation!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.addMode = false;
    $scope.addData = function() {
        $location.path("/purchaseQuote/add");
    };
    
   
        $scope.view = function(quotationNo) {
        
        
        var vendor = $scope.quotation.vendor;
        var quotationNum = $scope.quotation.quotationNo;
        var pod = $scope.quotation.pod!='' ? $scope.quotation.pod : '';
        var pol = $scope.quotation.pol!='' ? $scope.quotation.pol : '';
        var payerCode = $scope.quotation.payer;
        var validTo = $filter('date')($scope.quotation.validTo, 'dd/MM/yyyy');
        var validFrom = $filter('date')($scope.quotation.validFrom, 'dd/MM/yyyy');
        var vendor = $scope.quotation.vendor !='' ? $scope.quotation.vendor: '';
        var localObj = {
                "quotationNo":quotationNum,
                "pol":pol,
                "pod":pod,
                "payerCode":payerCode,
                "validFrom":validFrom,
                 "validTo":validTo,
                 "vendor" : vendor
        };
        var obj = {};
        obj[quotationNo] = localObj;
        $scope.$storage = $localStorage;
        if($scope.$storage[quotationNo] !=undefined){
            delete $scope.$storage[quotationNo];
        }
        $scope.$storage = $localStorage.$default(obj);
        $location.path("/purchaseQuote/view/" + quotationNo);
    }
        
        
        
        
        $scope.approveRow = function(quotationNo) {
            
            
            var vendor = $scope.quotation.vendor;
            var quotationNum = $scope.quotation.quotationNo;
            var pod = $scope.quotation.pod!='' ? $scope.quotation.pod : '';
            var pol = $scope.quotation.pol!='' ? $scope.quotation.pol : '';
            var payerCode = $scope.quotation.payer;
            var validTo = $filter('date')($scope.quotation.validTo, 'dd/MM/yyyy');
            var validFrom = $filter('date')($scope.quotation.validFrom, 'dd/MM/yyyy');
            var vendor = $scope.quotation.vendor !='' ? $scope.quotation.vendor: '';
            var localObj = {
                    "quotationNo":quotationNum,
                    "pol":pol,
                    "pod":pod,
                    "payerCode":payerCode,
                    "validFrom":validFrom,
                     "validTo":validTo,
                     "vendor" : vendor
            };
            var obj = {};
            obj[quotationNo] = localObj;
            $scope.$storage = $localStorage;
            if($scope.$storage[quotationNo] !=undefined){
                delete $scope.$storage[quotationNo];
            }
            $scope.$storage = $localStorage.$default(obj);
            $location.path("/purchaseQuote/approveView/" + quotationNo);
        }
            
        
        
        
    $rootScope.qutNumber = "";
    $scope.editRowBtn = function(quotationNo) {
        
        var vendor = $scope.quotation.vendor;
        var quotationNum = $scope.quotation.quotationNo;
        var pod = $scope.quotation.pod!='' ? $scope.quotation.pod : '';
        var pol = $scope.quotation.pol!='' ? $scope.quotation.pol : '';
        var payerCode = $scope.quotation.payer;
        var validTo = $filter('date')($scope.quotation.validTo, 'dd/MM/yyyy');
        var validFrom = $filter('date')($scope.quotation.validFrom, 'dd/MM/yyyy');
        var vendor = $scope.quotation.vendor !='' ? $scope.quotation.vendor: '';
        var localObj = {
                "quotationNo":quotationNum,
                "pol":pol,
                "pod":pod,
                "payerCode":payerCode,
                "validFrom":validFrom,
                 "validTo":validTo,
                 "vendor" : vendor
        };
        var obj = {};
        obj[quotationNo] = localObj;
        $scope.$storage = $localStorage;
        if($scope.$storage[quotationNo] !=undefined){
            delete $scope.$storage[quotationNo];
        }
        $scope.$storage = $localStorage.$default(obj);
        
        $rootScope.qutNumber=quotationNo;
        $location.path("/purchaseQuote/edit/" + quotationNo);
     /*   $http.post('app/PurchaseQuote/ckeckEstimateDone',quotationNo).success(function(data) {
            
            
            
            if(data.approvalStatus=='Updated' && data.approvalStatusDate !=null){
                
                data.approvalStatus ='Approved'
            }
            
            if(data.approvalStatus=='Updated' && data.approvalStatusDate ==null){
                
                data.approvalStatus =""
            }
         
            if(data.quoteCount <= 0){
                
                $location.path("/purchaseQuote/edit/" + quotationNo);
                
            }
            else{
                
                if(data.estimateCode ==  data.estimateCodeInPurQuote || data.estimateCodeInPurQuote == 'null'){
                    debugger
                    
                    if(data.approvalStatus == "null" || data.approvalStatus == "" ){
                        
                        ngDialog.open({
                            template : 'mailForEditQutApprovalAlert',
                            scope : $scope,
                            controller : $controller('mailForEditQutApprovalAlertCtrl', {
                                $scope : $scope,
                                $http : $http,
                                ngDialog : ngDialog,
                                logger : logger,
                                $injector : $injector,
                                sharedProperties : sharedProperties,
                                toaster : toaster,
                                $rootScope : $rootScope
                            }),
                            closeByEscape : false,
                        })
                        
                    }
                    else{
                        
                        if(data.approvalStatus =='Approved'){
                            
                            $location.path("/purchaseQuote/edit/" + quotationNo);
                        }
                        else if(data.approvalStatus =='Pending'){
                            
                            logger.logError("Request Already Send");

                        }
                        else if(data.approvalStatus == 'Rejected'){
                            
                            ngDialog.open({
                                template : 'mailForEditQutApprovalAlert',
                                scope : $scope,
                                controller : $controller('mailForEditQutApprovalAlertCtrl', {
                                    $scope : $scope,
                                    $http : $http,
                                    ngDialog : ngDialog,
                                    logger : logger,
                                    $injector : $injector,
                                    sharedProperties : sharedProperties,
                                    toaster : toaster,
                                    $rootScope : $rootScope
                                }),
                                closeByEscape : false,
                            })
                        }
                    }
                }
                else{
                    
                    ngDialog.open({
                        template : 'mailForEditQutApprovalAlert',
                        scope : $scope,
                        controller : $controller('mailForEditQutApprovalAlertCtrl', {
                            $scope : $scope,
                            $http : $http,
                            ngDialog : ngDialog,
                            logger : logger,
                            $injector : $injector,
                            sharedProperties : sharedProperties,
                            toaster : toaster,
                            $rootScope : $rootScope
                        }),
                        closeByEscape : false,
                    })

                }
              
            }

        });*/
    }
  
 
    var quotationNo1 =$location.search().quotationNo;
    function setVCalue(){
    if(quotationNo1!=undefined){
        $location.search('quotationNo', null);
        var searchObj = angular.fromJson($localStorage);
        var assignSearch = searchObj[quotationNo1];
        $scope.quotation1 = angular.copy($scope.quotation);
        if(assignSearch.pol!='' && assignSearch.pol!='undefined'){          
            $("#pol_id .selectivity-single-select-input").val(assignSearch.pol);
            var obj = $filter('filter')($scope.port, {
                id : assignSearch.pol
            });
            
            $scope.quotation.pol=  obj[0].id;
            $scope.quotation1.pol=obj[0].id;
          
        }
        if(assignSearch.pod!='' && assignSearch.pod!=undefined){
            $("#pod_id .selectivity-single-select-input").val(assignSearch.pod);
            var obj = $filter('filter')($scope.port, {
                id : assignSearch.pod
            });
            
            $scope.quotation.pod=  obj[0].id;
            $scope.quotation1.pod = obj[0].id;
        }
        if(assignSearch.quotationNo!=''&& assignSearch.quotationNo!=undefined){
            $("#quotationNo .selectivity-single-select-input").val(assignSearch.quotationNo);
            $scope.quotation1.quotationNo = assignSearch.quotationNo;
            $scope.quotation.quotationNo = assignSearch.quotationNo;
        }
        if(assignSearch.validFrom!=undefined){
            $("#validFrom").val(assignSearch.validFrom);
            $scope.quotation1.validFrom = assignSearch.validFrom; 
            $scope.quotation.validFrom = assignSearch.validFrom;
        }

        if(assignSearch.validTo!=undefined){
            $("#validTo").val(assignSearch.validTo);
            $scope.quotation.validTo = assignSearch.validTo;
            $scope.quotation1.validTo = assignSearch.validTo;
        }
         if(assignSearch.mlo!='')
        {
        $("#vendor_id .selectivity-single-select-input").val(assignSearch.mlo);
    
                $scope.quotation1.vendor = assignSearch.vendor;
                $scope.quotation.vendor = assignSearch.vendor;
            }
        
        console.log(searchObj[quotationNo]);
        }
    
  
    }
    $scope.mloList = [];
    $scope.getDropdownvalue = function() {
     
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;
        $http.get('app/PurchaseQuote/getMloMaster').success(function(datas) {
            $scope.vendorList = datas.lQuotationBean;
        }).error(function(data) {

        });
    
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });
    
        }).error(function(data) {

        });
    }

    $scope.getDropdownvalue();
    
    //new list changes added
    $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
        }).error(function(data) {

        });
    
     $scope.clearData = function(obj, name) {
        $scope.quotation[name] = '';
        $('#' + obj).find('input').focus();

    }
    $scope.sector='';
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
    $scope.generateSel('sector_id');
   $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
            $scope.cleardata('sector_id');
       
           
            var obj = QuotationService.getObject();

            if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '') || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                    || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || (angular.isDefined(obj.pol) && obj.pol != '') || (angular.isDefined(obj.pod) && obj.pod != '') 
                    || (angular.isDefined(obj.validTo) && obj.validTo != '') || (angular.isDefined(obj.payerCode) && obj.payerCode != '')) {
                $timeout(function() {
                    $scope.setData(obj);
                }, 2, false);
                }
           
        }).error(function(data) {

        });
     $scope.termsofshipmentList = []; 
     
     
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
     
       /* $scope.cleardata('poliso_id');
        $scope.cleardata('termsofshipment');
        $scope.cleardata('podiso_id');*/
        
    //new changes closed
    
    $scope.$watch('vendorList',function(newValue,oldValue){
       if(newValue!=undefined && quotationNo1!=undefined){
        //   $timeout(function(){
               setVCalue();
               $scope.search($scope.quotation);
         //  },100);
         // $scope.quotation = angular.copy($scope.quotation1);
       } else{
           $scope.getTranslationList();
       }
    });

});


app.controller('PurchaseQuoteCopyCtrl', function($scope,$stateParams,validationService,toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService) {

    $scope.downloadNewFile = function(id) {
        $("#tbnewExport"+id).bind('click', function() {
            //  alert('clicked');

        });
        $("#tbnewExport"+id).simulateClick('click');
    }
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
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
    $scope.quotation = {
            currency : '',
            exchangeRate : '',
            dataOfIssues : '',
            remarks : '',
            paymentTerms : '',
            vendor : '',
            paymentMode : 'Days',
            charges : [],
            quotationNo:'',
            veresk:false,
            prmoc:false,
            marsa:true,
            indiaPort:'',
            containerType:'',
            files:[]
        }
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.quotation.files=[];
    $scope.adduploadfiles=function(){
 var obj =[]
        
        if($scope.checkundefined($scope.excelfile)){
            logger.logError("Please select the file");
        }else{
            obj = $filter('filter')($scope.quotation.files, {
                filename :  $scope.excelfile.name
            },true);
		} if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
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
							$scope.files.push($scope.excelfile);
							$scope.quotation.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

	}
    $scope.deleteuploadfiles=function(filename){
        $scope.tempfiles=[];
        $scope.tempfilename=[];
        angular.forEach($scope.files, function(row, index) {
            if(filename != row.name){
                $scope.tempfiles.push(row);
            }
            
        });
        
        angular.forEach($scope.quotation.files, function(row, index) {
            if(filename != row.filename){
                $scope.tempfilename.push(row);
            }
            
        });
        $scope.files=$scope.tempfiles;
        $scope.quotation.files=$scope.tempfilename;
        
    }

    $scope.quotationEdit=$stateParams.quotationNo;
    $scope.vendorList=[];
    $scope.sectorList=[];
    $scope.portList=[];
    $scope.portListOrigin=[];
    
    $http.get('app/Quotation/portOrigin').success(function(datas) {
        debugger
        $scope.portListOrigin = datas;
  
}).error(function(data) {

});
    
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    $scope.today=function(){
        // Datepicker
        $('#dataOfIssuesDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false,
        })

        // Default value for date.
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.quotation.dataOfIssues = today;

    }
    $scope.containerTypeList=[];
    $scope.termsofshipmentList=[];
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FIFO";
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
        data = [{id:"T/S",text:"T/S"}];
        $scope.containerTypeList=data;
    }
    $scope.quotationTypeList=[];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);
        

    }
    $("#dataOfIssuesDate").on("dp.change", function(e) {
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
    });
    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                //    $scope.voyageList=[];
                $scope.voyageList = datas;
                //  $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.quotation.voyage = '';
        }

    });
    $scope.quotation.quotationNo=$stateParams.quotationNo;
    $scope.customerList=[];
    //$scope.portListOrigin=[];
    $scope.editdata=function(){
       
        $scope.getTermsOfShipment();
        $scope.getQuotationType();
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.customerList = datas.lQuotationBean;
        $http.get('app/PurchaseQuote/getMloMaster').success(function(datas) {
            $scope.vendorList = datas.lQuotationBean;
            $http.get('app/commonUtility/getSector').success(function(datas) {
                $scope.sectorList = datas.commonUtilityBean;
                /*$http.get('app/Quotation/portOrigin').success(function(datas) {
                    $scope.portListOrigin = datas.lQuotationBean;*/
                    
            
            $http.post('app/PurchaseQuote/copyQuotationDetails', $stateParams.quotationNo).success(function(data) {                    
                $scope.lQuotationobj = data.lQuotationBean;
                if (datas.success == true) {
                    var obj = $filter('filter')($scope.mloMaster, {
                        text : $scope.lQuotationobj[0].mloCode
                    });
                 
                   
                    $scope.quotation.vendor=$scope.lQuotationobj[0].mlo;
                    $scope.quotation = {
                            vendor : $scope.lQuotationobj[0].mlo,
                            currency : $scope.lQuotationobj[0].currency,
                            exchangeRate :  $scope.lQuotationobj[0].exchangeRate,
                            dataOfIssues :  $scope.lQuotationobj[0].dataOfIssue,
                            remarks : $scope.lQuotationobj[0].remarks,
                            paymentTerms : $scope.lQuotationobj[0].paymentTerms,                               
                            paymentMode : $scope.lQuotationobj[0].paymentMode,
                            charges : [],
                           veresk:$scope.lQuotationobj[0].veresk,
                           prmoc:$scope.lQuotationobj[0].prmoc,
                           marsa:$scope.lQuotationobj[0].marsa,
                           indiaPort:$scope.lQuotationobj[0].indiaPort,
                        //   portCode:$scope.lQuotationobj[0].portCode,
                           vessel:$scope.lQuotationobj[0].vessel,
                           voyage:$scope.lQuotationobj[0].voyage,
                           quotationType:$scope.lQuotationobj[0].quotationType,
                           containerType:$scope.lQuotationobj[0].containerType,
                           files:[]
                        }
                    $scope.today();
                    $scope.quotation.charges = [{chargesDetails:[]}];
                   
                    angular.forEach($scope.lQuotationobj[0].charges[0].chargesDetails, function(row, index) {
                        $http.post('app/Quotation/getServicePort', row.sectorCode).success(function(data) {
                            var table = {};
                            table =  {
                                    select : '',
                                    service : row.sectorCode,
                                    pol : row.pol,
                                    pod : row.pod,
                                    subValidfroms : row.validFrom,
                                    subValidTos : row.validTill,                              
                                    sectorCode : row.sectorCode,
                                    portList:data,
                                    termsofshipment:row.termsofshipment,
                                    customer:row.customer,
                                    portCode:row.portCode
                                } ;
                            $scope.quotation.charges[0].chargesDetails.push(table);
                            $scope.quotation.currency=$scope.lQuotationobj[0].currency;
                            $http.get('app/Quotation/handsonData').success(function(datas) {
                                if (datas.success == true) {
                                    var data = datas.ldata;
                                    $scope.surcharge = data[0].surchargeDefault;
                                    $scope.surchargesData = data[0].surchargeDefault;
                                    $scope.defaultdata = angular.copy($scope.surchargesData);
                                    $scope.container = data[0].container;
                                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                                    angular.forEach($scope.lQuotationobj[0].charges[0].chargesDetails, function(row, index) {
                                        hideActivePapers(index, 'handson', row.handson, $scope.container,false);
                                        $('#subValidToDate'+index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                        })
                                        $("#subValidToDate"+index).on("dp.change", function(e) {
                                            var from = $("#subValidfrom"+index).val();
                                            $scope.quotation.charges[0].chargesDetails[index].subValidTos = $('#subValidTo'+index).val();
                                            var date = from.split("/");
                                            from = new Date(date[2], date[1] - 1, date[0]);
                                            var to = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid To greater then  Valid From");
                                                $("#subValidTo"+index).val('')
                                                $scope.quotation.charges[0].chargesDetails[index].subValidTos = $('#subValidTo'+index).val();
                                            }

                                        });
                                        $('#subValidfromDate'+index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                        })
                                        $("#subValidfromDate"+index).on("dp.change", function(e) {
                                            var to = $("#subValidTo"+index).val();
                                            $scope.quotation.charges[0].chargesDetails[index].subValidfroms = $('#subValidfrom'+index).val();
                                            var date = to.split("/");
                                            to = new Date(date[2], date[1] - 1, date[0]);

                                            var from = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid From less then  Valid To");
                                                $("#subValidfrom"+index).val('')
                                                $scope.quotation.charges[0].chargesDetails[index].subValidfroms = $('#subValidfrom'+index).val();
                                            }

                                        });
                                        
                                      
                                       
                                    });
                                    

                                    

                                }
                                $scope.quotationEdit=$stateParams.quotationNo;
                            }).error(function(data) {

                            });
                        });
                    
                     
                     
                       
                    });
                   
                    
              
           
            }
            }).error(function(data) {

            });
        }).error(function(data) {

        });
                
           /* }).error(function(data) {

            });*/
                 
        
        }).error(function(data) {

        });
        }).error(function(data) {

        });
    }).error(function(data) {

    });
      
    }
    
    $scope.dropdownvalues=function(){
        $scope.today();
        $scope.getTermsOfShipment();
        $scope.getQuotationType();
        var table={};
        table.chargesDetails = [ {
            select : '',
            service : '',
            pol : '',
            pod : '',
            subValidfroms : '',
            subValidTos : '',
            portList:[],
            rowheader : [],
            termsofshipment:'FIFO',
            customer:'',
            portCode:''
        } ];
        $scope.quotation.charges.push(table);
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.customerList = datas.lQuotationBean;
        }).error(function(data) {

        });
/*$http.get('app/Quotation/portOrigin').success(function(datas) {
            
            $scope.portListOrigin = datas.lQuotationBean;
      
    }).error(function(data) {

    });*/
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container,false);

                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    $scope.quotation.charges[0].chargesDetails[0].subValidTos = $('#subValidTo0').val();
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('')
                        $scope.quotation.charges[0].chargesDetails[0].subValidTos = $('#subValidTo0').val();
                    }

                });
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    $scope.quotation.charges[0].chargesDetails[0].subValidfroms = $('#subValidfrom0').val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('')
                        $scope.quotation.charges[0].chargesDetails[0].subValidfroms = $('#subValidfrom0').val();
                    }

                });

            }
        }).error(function(data) {

        });

        $http.get('app/PurchaseQuote/getMloMaster').success(function(datas) {
            $scope.vendorList = datas.lQuotationBean;
        }).error(function(data) {

        });
        $http.get('app/commonUtility/getSector').success(function(datas) {
            debugger
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
        
      /*  $http.get('app/Quotation/portOrigin').success(function(datas) {
            
            $scope.portListOrigin = datas;
      
    }).error(function(data) {

    });*/

    }
    
    $scope.copyQuot = function(index, row) {
        var idx = index - 1;
  
        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }
    
    $scope.$watch('quotation.vendor', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var list = angular.copy(newValue);
            var obj = $filter('filter')($scope.vendorList, {
                id : newValue
            });
            
            $scope.quotation.currency = obj[0].currencyCode;
            $scope.quotation.exchangeRate = obj[0].exchangeRate
        } else {
           // $scope.quotation.currency = '';
            //$scope.quotation.exchangeRate = 1;
        }
    });
    $scope.$watch('quotation.currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/PurchaseQuote/getExchangeRate', newValue).success(function(datas) {               
                $scope.quotation.exchangeRate = datas.code;             
            }).error(function(data) {

            });
        }
    });
    $scope.currencyList =[];
    $http.get('app/portTariff/currency').success(function(datas) {
        if (datas.success) {
            $scope.currencyList = datas.lPortTariffBean;
        }
    }).error(function(data) {

    });
    $scope.addRow = function(tables) {

        var table = {
            select : '',
            service : '',
            pol : '',
            pod : '',
            subValidfroms : '',
            subValidTos : '',
            portList:[],
            rowheader : [],
            termsofshipment:'FIFO',
            customer:''
        };
        tables.chargesDetails.push(table);
        var len = tables.chargesDetails.length;

        var ln = len - 1;
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surchargeDefault;

                hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container,false);
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                $('#subValidToDate' + ln).on("dp.change", function(e) {
                    var from = $('#subValidfrom' + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $('#subValidTo' + ln).val('')
                    }

                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                $('#subValidfromDate' + ln).on("dp.change", function(e) {
                    var to = $('#subValidTo' + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $('#subValidfrom' + ln).val('');
                    }

                });
                $("#subValidToDate"+ ln).on("dp.change", function(e) {
                    $scope.quotation.charges[0].chargesDetails[0].subValidTos = $('#subValidTo'+ ln).val();
                });
                
                $("#subValidfromDate"+ ln).on("dp.change", function(e) {
                    $scope.quotation.charges[0].chargesDetails[0].subValidfroms = $('#subValidfrom'+ ln).val();
                });
            }
        }).error(function(data) {

        });
        }).error(function(data) {

        });
        

    };
    
    $scope.functiondata=function(){
        $scope.id = $stateParams.quotationNo;
        if($scope.id!=undefined && $scope.id !=null && $scope.id!=''){
            
           
          $scope.editdata();
          $scope.edit=true;
        }else{
            $scope.edit=false;
            $scope.dropdownvalues();
        }
    }
    $scope.functiondata();
    $scope.onSave = function(quotationForm) {
        
        if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.save(quotationForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
 $scope.onUpdate = function(transQuotForm) {
        
        if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.update(quotationForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
    $scope.save = function() {
        debugger
        var quotation = $scope.quotation;
        var saveBlock=false;
            angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;
                row.subValidfroms = $('#subValidfrom' + index).val();
                row.subValidTos = $('#subValidTo' + index).val();

                if(!saveBlock){
                    if(row.handson!=null && row.handson!= undefined && row.handson.length>0){
                        for(var it=0;it<$scope.quotation.charges[0].chargesDetails.length;it++){
                            if(it!=index  
                                    && $scope.quotation.charges[0].chargesDetails[index].pol==$scope.quotation.charges[0].chargesDetails[it].pol 
                                    && $scope.quotation.charges[0].chargesDetails[index].pod==$scope.quotation.charges[0].chargesDetails[it].pod){
                                saveBlock=true;
                                break;
                            }
                        }
                    } else if(row.handson==null && row.handson== undefined){
                        saveBlock=true;
                       // break;
                    }
                   
                }else{
                    logger.logError("Please check charges list/ port pairs");
                }
            });

		var invalid = false;
		var msg = '';

		angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {

			angular.forEach($scope.quotation.charges[0].chargesDetails, function(subrow, subindex) {
				if (subindex != index) {
					if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.termsofshipment == row.termsofshipment 
					&& subrow.service == row.service && subrow.subValidfroms == row.subValidfroms && subrow.subValidTos == row.subValidTos) {
						msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
						invalid = true;
						saveBlock = true;
					}
				}
			});

		});
		if (invalid) {
			logger.logError(msg);
			return false;
		}

            if(!saveBlock){
                $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                console.log(quotation);
                $http.post('app/PurchaseQuote/saveQuotation', $scope.quotation).success(function(data) {
                    if(data.success==true){
                        if($scope.files.length>0){
                            
                            
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                            });
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                            console.log(data)
                        }else{
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                            console.log(data)
                        }
                     
                    }else{
                        logger.logError(data.message);
                    }
                   
                    console.log(data)

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Same port pair available!");
            }

            
        }

    
    $scope.update = function() {
        var quotation = $scope.quotation;
        var saveBlock = false;
            angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;
                row.subValidfroms = $('#subValidfrom' + index).val();
                row.subValidTos = $('#subValidTo' + index).val();
                
                if(!saveBlock){
                    if(row.handson!=null && row.handson!= undefined && row.handson.length>0){
                        for(var it=0;it<$scope.quotation.charges[0].chargesDetails.length;it++){
                            if(it!=index  
                                    && $scope.quotation.charges[0].chargesDetails[index].pol==$scope.quotation.charges[0].chargesDetails[it].pol 
                                    && $scope.quotation.charges[0].chargesDetails[index].pod==$scope.quotation.charges[0].chargesDetails[it].pod){
                                saveBlock=true;
                                break;
                            }
                        }
                    } else if(row.handson==null && row.handson== undefined){
                        saveBlock=true;
                      //  break;
                    }
                   
                }else{
                    logger.logError("Please check charges list/ port pairs");
                }
            });
            
		var invalid = false;
		var msg = '';

		angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {

			angular.forEach($scope.quotation.charges[0].chargesDetails, function(subrow, subindex) {
				if (subindex != index) {
					if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.termsofshipment == row.termsofshipment 
					&& subrow.service == row.service && subrow.subValidfroms == row.subValidfroms && subrow.subValidTos == row.subValidTos) {
						msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
						invalid = true;
						saveBlock = true;
					}
				}
			});

		});
		if (invalid) {
			logger.logError(msg);
			return false;
		}

            if(!saveBlock){
                $scope.quotation.quotationNo = $stateParams.quotationNo;
                $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                console.log(quotation);
                $http.post('app/PurchaseQuote/updateQuotation ', $scope.quotation).success(function(data) {
                    if(data.success==true){
                        if($scope.files.length>0){
                            
                            
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                            });
                          
                        }
                        logger.logSuccess("Data Updated Successfully");
                        $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                        console.log(data)
                    }else{
                        logger.logError(data.message);
                    }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please check port pairs/rate");
            }

            
        }
    
    function hideActivePapers(index, handsontable, data, container,approve) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL" ],
            colWidths : [ 300, 80, 80, 80, 80, 80, 80, 100],
            
            columns : [ {
               
                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.00",
                "type" : "numeric",
                "default" : 0.00
            }, {
                "data" : "M40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.00",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : ["NIL"],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : true,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {

                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                }

            } ,cells : function(r, c, prop) {
                var cellProperties = {};
                
                if(approve!='' && approve !=null && approve!=undefined && approve!='null' && approve){
                    cellProperties.readOnly = approve;
                }
                return cellProperties;
            }

        });

    }
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.chargesDetails = $scope.tablerow;
    };

    $scope.cancel = function() {
        $location.path("/purchaseQuote/list").search({'quotationNo': $stateParams.quotationNo}); 

    };


});
app.controller('PurchaseQuoteconvertCtrl', function($scope,$stateParams,validationService,toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService) {

    $scope.quotation = {
            currency : '',
            exchangeRate : '',
            dataOfIssues : '',
            remarks : '',
            paymentTerms : '',
            vendor : '',
            paymentMode : 'Days',
            charges : [],
            quotationNo:'',
            veresk:false,
            prmoc:false,
            
        }
    $scope.quotationEdit=$stateParams.quotationNo;
    $scope.vendorList=[];
    $scope.sectorList=[];
    $scope.portList=[];
    
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    $scope.today=function(){
        // Datepicker
        $('#dataOfIssuesDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false,
        })

        // Default value for date.
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.quotation.dataOfIssues = today;

    }
    
    $("#dataOfIssuesDate").on("dp.change", function(e) {
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
    });
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    $scope.termsofshipmentList=[];
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FIFO";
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
    }
    $scope.quotationTypeList=[];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);
        

    }
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    $scope.quotation.quotationNo=$stateParams.quotationNo;
    $scope.customerList =[];
    $scope.editdata=function(){
        
        $scope.getTermsOfShipment();
        $scope.getQuotationType();
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.customerList = datas.lQuotationBean;
       
        $http.get('app/PurchaseQuote/getMloMaster').success(function(datas) {
            $scope.vendorList = datas.lQuotationBean;
            $http.get('app/commonUtility/getSector').success(function(datas) {
                $scope.sectorList = datas.commonUtilityBean;
            $http.post('app/PurchaseQuote/quotfrompurSummary', $stateParams.quotationNo).success(function(data) {                    
                $scope.lQuotationobj = data.lQuotationBean;
                if (datas.success == true) {
                    var obj = $filter('filter')($scope.mloMaster, {
                        text : $scope.lQuotationobj[0].mloCode
                    },true);
                 
                   
                    $scope.quotation.vendor=$scope.lQuotationobj[0].mlo;
                    $scope.quotation = {
                            vendor : $scope.lQuotationobj[0].mlo,
                            currency : $scope.lQuotationobj[0].currency,
                            exchangeRate :  $scope.lQuotationobj[0].exchangeRate,
                            dataOfIssues :  $scope.lQuotationobj[0].dataOfIssue,
                            remarks : $scope.lQuotationobj[0].remarks,
                            paymentTerms : $scope.lQuotationobj[0].paymentTerms,                               
                            paymentMode : $scope.lQuotationobj[0].paymentMode,
                            updationhistory:$scope.lQuotationobj[0].updationhistory,
                            charges : [],
                            veresk:$scope.lQuotationobj[0].veresk,
                            prmoc:$scope.lQuotationobj[0].prmoc,
                            
                            vessel:$scope.lQuotationobj[0].vessel,
                            voyage:$scope.lQuotationobj[0].voyage,
                            quotationType:$scope.lQuotationobj[0].quotationType,
                            containerType:$scope.lQuotationobj[0].containerType
                        }
                    $scope.quotation.charges = [{chargesDetails:[]}];
                    angular.forEach($scope.lQuotationobj[0].charges[0].chargesDetails, function(row, index) {
                        if($scope.checkundefined(row.sectorCode)){
                            row.sectorCode='ADHOC';
                        }
                        $http.post('app/Quotation/getServicePort', row.sectorCode).success(function(data) {
                            var table = {};
                            table =  {
                                    select : '',
                                    service : row.sectorCode,
                                    pol : row.pol,
                                    pod : row.pod,
                                    subValidfroms : row.validFrom,
                                    subValidTos : row.validTill,                              
                                    sectorCode : row.sectorCode,
                                    portList:data,
                                    termsofshipment:row.termsofshipment,
                                    customer:row.customer,
                                    disabled:false
                                } ;
                             
                            $scope.quotation.charges[0].chargesDetails.push(table);
                            $scope.quotation.currency=$scope.lQuotationobj[0].currency;
                            $http.get('app/Quotation/handsonData').success(function(datas) {
                                if (datas.success == true) {
                                    var data = datas.ldata;
                                    $scope.surcharge = data[0].surchargeDefault;
                                    $scope.surchargesData = data[0].surchargeDefault;
                                    $scope.defaultdata = angular.copy($scope.surchargesData);
                                    $scope.container = data[0].container;
                                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                                    angular.forEach($scope.lQuotationobj[0].charges[0].chargesDetails, function(row, index) {
                                        hideActivePapers(index, 'handson', row.handson, $scope.container,table.disabled);
                                        $('#subValidToDate'+index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                        })
                                        $("#subValidToDate"+index).on("dp.change", function(e) {
                                            var from = $("#subValidfrom"+index).val();
                                            $scope.quotation.charges[0].chargesDetails[index].subValidTos = $('#subValidTo'+index).val();
                                            var date = from.split("/");
                                            from = new Date(date[2], date[1] - 1, date[0]);
                                            var to = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid To greater then  Valid From");
                                                $("#subValidTo"+index).val('')
                                                $scope.quotation.charges[0].chargesDetails[index].subValidTos = $('#subValidTo'+index).val();
                                            }

                                        });
                                        $('#subValidfromDate'+index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                        })
                                        $("#subValidfromDate"+index).on("dp.change", function(e) {
                                            var to = $("#subValidTo"+index).val();
                                            $scope.quotation.charges[0].chargesDetails[index].subValidfroms = $('#subValidfrom'+index).val();
                                            var date = to.split("/");
                                            to = new Date(date[2], date[1] - 1, date[0]);

                                            var from = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid From less then  Valid To");
                                                $("#subValidfrom"+index).val('')
                                                $scope.quotation.charges[0].chargesDetails[index].subValidfroms = $('#subValidfrom'+index).val();
                                            }

                                        });
                                        
                                      
                                       
                                    });
                                    

                                    

                                }
                                $scope.quotationEdit=$stateParams.quotationNo;
                            }).error(function(data) {

                            });
                        });
                    
                     
                     
                       
                    });
                   
                    
              
          
            }
            }).error(function(data) {

            });
        }).error(function(data) {

        });
        
        }).error(function(data) {

        });
        }).error(function(data) {

        });
        }).error(function(data) {

        });
    }
    
 
    
    $scope.copyQuot = function(index, row) {
        var idx = index - 1;
  
        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }

    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                //    $scope.voyageList=[];
                $scope.voyageList = datas;
                //  $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.quotation.voyage = '';
        }

    });
    $scope.$watch('quotation.vendor', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var list = angular.copy(newValue);
            var obj = $filter('filter')($scope.vendorList, {
                id : newValue
            });
            
            $scope.quotation.currency = obj[0].currencyCode;
            $scope.quotation.exchangeRate = obj[0].exchangeRate
        } else {
            $scope.quotation.currency = '';
            $scope.quotation.exchangeRate = 1;
        }
    });
    $scope.$watch('quotation.currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/PurchaseQuote/getExchangeRate', newValue).success(function(datas) {               
                $scope.quotation.exchangeRate = datas.code;             
            }).error(function(data) {

            });
        }
    });
    $scope.currencyList =[];
    $http.get('app/portTariff/currency').success(function(datas) {
        if (datas.success) {
            $scope.currencyList = datas.lPortTariffBean;
        }
    }).error(function(data) {

    });
    
    $scope.addRow = function(tables) {

        var table = {
            select : '',
            service : '',
            pol : '',
            pod : '',
            subValidfroms : '',
            subValidTos : '',
            portList:[],
            termsofshipment:'FIFO',
            rowheader : [],
            customer:'',
            portCode:''
        };
        tables.chargesDetails.push(table);
        var len = tables.chargesDetails.length;

        var ln = len - 1;
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surchargeDefault;

                hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container,false);
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                $('#subValidToDate' + ln).on("dp.change", function(e) {
                    var from = $('#subValidfrom' + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $('#subValidTo' + ln).val('')
                    }

                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                $('#subValidfromDate' + ln).on("dp.change", function(e) {
                    var to = $('#subValidTo' + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $('#subValidfrom' + ln).val('');
                    }

                });
                $("#subValidToDate"+ ln).on("dp.change", function(e) {
                    $scope.quotation.charges[0].chargesDetails[0].subValidTos = $('#subValidTo'+ ln).val();
                });
                
                $("#subValidfromDate"+ ln).on("dp.change", function(e) {
                    $scope.quotation.charges[0].chargesDetails[0].subValidfroms = $('#subValidfrom'+ ln).val();
                });
            }
        }).error(function(data) {

        });
        }).error(function(data) {

        });
        

    };
    
    $scope.functiondata=function(){
        $scope.id = $stateParams.quotationNo;
        
        $scope.edit=false;
          $scope.editdata();
      
    }
    $scope.functiondata();
    $scope.onSave = function(quotationForm) {
        
        if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.save(quotationForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
 $scope.onUpdate = function(transQuotForm) {
        
        if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.update(quotationForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
    $scope.save = function() {
        var quotation = $scope.quotation;
            var saveBlock = false;
            angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;
                row.subValidfroms = $('#subValidfrom' + index).val();
                row.subValidTos = $('#subValidTo' + index).val();

                if(!saveBlock){
                    if(row.handson!=null && row.handson!= undefined && row.handson.length>0){
                        for(var it=0;it<$scope.quotation.charges[0].chargesDetails.length;it++){
                            if(it!=index  
                                    && $scope.quotation.charges[0].chargesDetails[index].pol==$scope.quotation.charges[0].chargesDetails[it].pol 
                                    && $scope.quotation.charges[0].chargesDetails[index].pod==$scope.quotation.charges[0].chargesDetails[it].pod){
                                saveBlock=true;
                                break;
                            }
                        }
                    } else if(row.handson==null && row.handson== undefined){
                        saveBlock=true;
                     //   break;
                    }
                   
                }else{
                    logger.logError("Please check charges list/ port pairs");
                }
            });
            
            
		var invalid = false;
		var msg = '';

		angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {

			angular.forEach($scope.quotation.charges[0].chargesDetails, function(subrow, subindex) {
				if (subindex != index) {
					if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.termsofshipment == row.termsofshipment 
					&& subrow.service == row.service && subrow.subValidfroms == row.subValidfroms && subrow.subValidTos == row.subValidTos) {
						msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
						invalid = true;
						saveBlock = true;
					}
				}
			});

		});
		if (invalid) {
			logger.logError(msg);
			return false;
		}

            if(!saveBlock){
                $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                console.log(quotation);
                $http.post('app/PurchaseQuote/saveQuotation', $scope.quotation).success(function(data) {
                    if(data.success==true){
                    logger.logSuccess("Data Saved Successfully");
                    $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                    console.log(data)
                }else{
                    logger.logError(data.message);
                }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please check charges list/ port pairs");
            }

        }

    
    $scope.update = function() {
        var quotation = $scope.quotation;
        
        var validRemarks="";
            var saveBlock = false;
            angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;           
                row.subValidfroms = $('#subValidfrom' + index).val();
                row.subValidTos = $('#subValidTo' + index).val();
                validRemarks = validRemarks + " V.F :"+row.subValidfroms +" ,V.T :"+row.subValidTos;
                
                if(index>0){
                    validRemarks=validRemarks+" / ";
                }
                if(!saveBlock){
                    if(row.handson!=null && row.handson!= undefined && row.handson.length>0){
                        for(var it=0;it<$scope.quotation.charges[0].chargesDetails.length;it++){
                            if(it!=index  
                                    && $scope.quotation.charges[0].chargesDetails[index].pol==$scope.quotation.charges[0].chargesDetails[it].pol 
                                    && $scope.quotation.charges[0].chargesDetails[index].pod==$scope.quotation.charges[0].chargesDetails[it].pod){
                                saveBlock=true;
                                break;
                            }
                        }
                    } else if(row.handson==null && row.handson== undefined){
                        saveBlock=true;
                      //  break;
                    }
                   
                }else{
                    logger.logError("Please check charges list/ port pairs");
                }
            });
            
            
		var invalid = false;
		var msg = '';

		angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {

			angular.forEach($scope.quotation.charges[0].chargesDetails, function(subrow, subindex) {
				if (subindex != index) {
					if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.termsofshipment == row.termsofshipment 
					&& subrow.service == row.service && subrow.subValidfroms == row.subValidfroms && subrow.subValidTos == row.subValidTos) {
						msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
						invalid = true;
						saveBlock = true;
					}
				}
			});

		});
		if (invalid) {
			logger.logError(msg);
			return false;
		}

            if(!saveBlock){
                $scope.quotation.quotationNo = $stateParams.quotationNo;

                $scope.quotation.validRemarks = validRemarks;
                $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                console.log(quotation);
                $http.post('app/PurchaseQuote/updateQuotation ', $scope.quotation).success(function(data) {
                    if(data.success==true){
                    logger.logSuccess("Data Updated Successfully");
                    $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                    console.log(data)
                }else{
                    logger.logError(data.message);
                }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please check charges list/ port pairs");
            }

        }
    
    function hideActivePapers(index, handsontable, data, container,approve) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL"],
            colWidths : [ 300, 80, 80, 80, 80, 80, 80, 100],
            
            columns : [ {
               
                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.00",
                "type" : "numeric",
                "default" : 0.00
            }, {
                "data" : "M40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.00",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : ["NIL"],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : true,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {

                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                }

            },cells : function(r, c, prop) {
                var cellProperties = {};
                
                if($scope.quotation.charges[0].chargesDetails[index].disabled){
                    cellProperties.readOnly = true;
                }
                return cellProperties;
            }

        });

    }
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.chargesDetails = $scope.tablerow;
    };

    $scope.cancel = function() {
        $location.path("/purchaseQuote/list").search({'quotationNo': $stateParams.quotationNo});;

    };


});
app.controller('PurchaseQuoteSelAddCtrl', function($scope,$stateParams,validationService,toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService) {
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport"+id).bind('click', function() {
            //  alert('clicked');

        });
        $("#tbnewExport"+id).simulateClick('click');
    }
    $scope.quotation = {
            currency : '',
            exchangeRate : '',
            dataOfIssues : '',
            remarks : '',
            paymentTerms : '',
            vendor : '',
            paymentMode : 'Days',
            charges : [],
            quotationNo:'',
            voyage:'',
            vessel:'',
            quotationType:'',
            marsa:true,
            indiaPort:'',
            containerType:'',
            files:[]
            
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
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    $scope.files=[];
    $scope.quotation.files=[];
    $scope.adduploadfiles=function(){
 var obj =[]
        
        if($scope.checkundefined($scope.excelfile)){
            logger.logError("Please select the file");
        }else{
            obj = $filter('filter')($scope.quotation.files, {
                filename :  $scope.excelfile.name
            },true);
        }if(obj!=undefined && obj.length>0){
            logger.logError($scope.excelfile.name +" same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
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
							$scope.files.push($scope.excelfile);
							$scope.quotation.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

    }
    $scope.deleteuploadfiles=function(filename){
        $scope.tempfiles=[];
        $scope.tempfilename=[];
        angular.forEach($scope.files, function(row, index) {
            if(filename != row.name){
                $scope.tempfiles.push(row);
            }
            
        });
        
        angular.forEach($scope.quotation.files, function(row, index) {
            if(filename != row.filename){
                $scope.tempfilename.push(row);
            }
            
        });
        $scope.files=$scope.tempfiles;
        $scope.quotation.files=$scope.tempfilename;
        
    }
   
    $scope.quotationEdit=$stateParams.quotationNo;
    $scope.vendorList=[];
    $scope.sectorList=[];
    $scope.portList=[];
    $scope.portListOrigin=[];
    
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    $scope.today=function(){
        // Datepicker
        $('#dataOfIssuesDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false,
        })

        // Default value for date.
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.quotation.dataOfIssues = today;

    }
    
    $("#dataOfIssuesDate").on("dp.change", function(e) {
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
    });
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    $scope.vesselList=[];
    $scope.voyageList=[];
    $scope.containerTypeList=[];
    $scope.termsofshipmentList=[];
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FIFO";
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
        data = [{id:"T/S",text:"T/S"}];
        $scope.containerTypeList=data;
    }
    $scope.quotationTypeList=[];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);
        

    }
    $scope.quotation.quotationNo=$stateParams.quotationNo;
    $scope.customerList =[];
    $scope.editdata=function(){
        
        $scope.getTermsOfShipment();
        $scope.getQuotationType();
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.customerList = datas.lQuotationBean;
       
        $http.get('app/PurchaseQuote/getMloMaster').success(function(datas) {
            $scope.vendorList = datas.lQuotationBean;
            $http.get('app/commonUtility/getSector').success(function(datas) {
                $scope.sectorList = datas.commonUtilityBean;
               /* $http.get('app/Quotation/portOrigin').success(function(datas) {
                  $scope.portListOrigin = datas.lQuotationBean;*/
                   
               
                    
            $http.post('app/PurchaseQuote/editQuotationDetails', $stateParams.quotationNo).success(function(data) {                    
                $scope.lQuotationobj = data.lQuotationBean;
                if (datas.success == true) {
                    var obj = $filter('filter')($scope.mloMaster, {
                        text : $scope.lQuotationobj[0].mloCode
                    });
                 
                   
                    $scope.quotation.vendor=$scope.lQuotationobj[0].mlo;
                    $scope.quotation = {
                            vendor : $scope.lQuotationobj[0].mlo,
                            currency : $scope.lQuotationobj[0].currency,
                            exchangeRate :  $scope.lQuotationobj[0].exchangeRate,
                            dataOfIssues :  $scope.lQuotationobj[0].dataOfIssue,
                            remarks : $scope.lQuotationobj[0].remarks,
                            paymentTerms : $scope.lQuotationobj[0].paymentTerms,                               
                            paymentMode : $scope.lQuotationobj[0].paymentMode,
                            updationhistory:$scope.lQuotationobj[0].updationhistory,
                            charges : [],
                            vessel:$scope.lQuotationobj[0].vessel,
                            voyage:$scope.lQuotationobj[0].voyage,
                            quotationType:$scope.lQuotationobj[0].quotationType,
                            containerType:$scope.lQuotationobj[0].containerType,
                            veresk:$scope.lQuotationobj[0].veresk,
                            prmoc:$scope.lQuotationobj[0].prmoc,
                            marsa:$scope.lQuotationobj[0].marsa,
                            indiaPort:$scope.lQuotationobj[0].indiaPort,
                            portCode:$scope.lQuotationobj[0].portCode,
                            files:$scope.lQuotationobj[0].files
                            
                        }
                    $scope.quotation.charges = [{chargesDetails:[]}];
                    angular.forEach($scope.lQuotationobj[0].charges[0].chargesDetails, function(row, index) {
                        $http.post('app/Quotation/getServicePort', row.sectorCode).success(function(data) {
                            var table = {};
                            table =  {
                                    select : '',
                                    service : row.sectorCode,
                                    pol : row.pol,
                                    pod : row.pod,
                                    subValidfroms : row.validFrom,
                                    subValidTos : row.validTill,                              
                                    sectorCode : row.sectorCode,
                                    portList:data,
                                    termsofshipment:row.termsofshipment,
                                    customer:row.customer,
                                    portCode:row.portCode,
                                    disabled:false,
                                    sailingDt:row.sailingDt,
                                    approvedCharges:row.approvedCharges
                                } ;
                            if(!$scope.checkundefined(row.approved) && row.approved=='Y'){
                                table.disabled=true;
                                $scope.disabled=true;
                            }
                            $scope.quotation.charges[0].chargesDetails.push(table);
                            $scope.quotation.currency=$scope.lQuotationobj[0].currency;
                            $http.get('app/Quotation/handsonData').success(function(datas) {
                                if (datas.success == true) {
                                    var data = datas.ldata;
                                    $scope.surcharge = data[0].surchargeDefault;
                                    $scope.surchargesData = data[0].surchargeDefault;
                                    $scope.defaultdata = angular.copy($scope.surchargesData);
                                    $scope.container = data[0].container;
                                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                                    angular.forEach($scope.lQuotationobj[0].charges[0].chargesDetails, function(row, index) {
                                        hideActivePapers(index, 'handson', row.handson, $scope.container,table.disabled);
                                        $('#subValidToDate'+index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                        })
                                        $("#subValidToDate"+index).on("dp.change", function(e) {
                                            var from = $("#subValidfrom"+index).val();
                                            $scope.quotation.charges[0].chargesDetails[index].subValidTos = $('#subValidTo'+index).val();
                                            var date = from.split("/");
                                            from = new Date(date[2], date[1] - 1, date[0]);
                                            var to = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid To greater then  Valid From");
                                                $("#subValidTo"+index).val('')
                                                $scope.quotation.charges[0].chargesDetails[index].subValidTos = $('#subValidTo'+index).val();
                                            }

                                        });
                                        $('#subValidfromDate'+index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                        })
                                        $("#subValidfromDate"+index).on("dp.change", function(e) {
                                            var to = $("#subValidTo"+index).val();
                                            $scope.quotation.charges[0].chargesDetails[index].subValidfroms = $('#subValidfrom'+index).val();
                                            var date = to.split("/");
                                            to = new Date(date[2], date[1] - 1, date[0]);

                                            var from = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid From less then  Valid To");
                                                $("#subValidfrom"+index).val('')
                                                $scope.quotation.charges[0].chargesDetails[index].subValidfroms = $('#subValidfrom'+index).val();
                                            }

                                        });
                                        
                                      
                                       
                                    });
                                    

                                    

                                }
                                $scope.quotationEdit=$stateParams.quotationNo;
                            }).error(function(data) {

                            });
                        });
                    
                     
                     
                       
                    });
                   
                    
              
          
            }
            }).error(function(data) {

            });
                }).error(function(data) {

                });
        }).error(function(data) {

        });
        
        }).error(function(data) {

        });
        }).error(function(data) {

        });
        /*}).error(function(data) {

        });*/
    }
    
    $scope.dropdownvalues=function(){
        $scope.today();
        $scope.getTermsOfShipment();
        $scope.getQuotationType();
        var table={};
        table.chargesDetails = [ {
            select : '',
            service : '',
            pol : '',
            pod : '',
            subValidfroms : '',
            subValidTos : '',
            portList:[],
            rowheader : [],
            termsofshipment:'FIFO',
            customer:'',
            portCode:'',
            sailingDt:''
        } ];
        $scope.quotation.charges.push(table);
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(data) {

        });
            
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container,false);

                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    $scope.quotation.charges[0].chargesDetails[0].subValidTos = $('#subValidTo0').val();
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('')
                        $scope.quotation.charges[0].chargesDetails[0].subValidTos = $('#subValidTo0').val();
                    }

                });
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    $scope.quotation.charges[0].chargesDetails[0].subValidfroms = $('#subValidfrom0').val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('')
                        $scope.quotation.charges[0].chargesDetails[0].subValidfroms = $('#subValidfrom0').val();
                    }

                });

            }
        }).error(function(data) {

        });
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.customerList = datas.lQuotationBean;
        }).error(function(data) {

        });
        $http.get('app/PurchaseQuote/getMloMaster').success(function(datas) {
            $scope.vendorList = datas.lQuotationBean;
        }).error(function(data) {

        });
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
        $http.get('app/Quotation/portOrigin').success(function(datas) {
          
                $scope.portListOrigin = datas;
          
        }).error(function(data) {

        });

    }
    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {               
                $scope.voyageList = datas; 
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.quotation.voyage = '';
        }

    });
    $scope.copyQuot = function(index, row) {
        var idx = index - 1;
  
        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }
    
    $scope.$watch('quotation.vendor', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var list = angular.copy(newValue);
            var obj = $filter('filter')($scope.vendorList, {
                id : newValue
            });
            
            $scope.quotation.currency = obj[0].currencyCode;
            $scope.quotation.exchangeRate = obj[0].exchangeRate
        } else {
            $scope.quotation.currency = '';
            $scope.quotation.exchangeRate = 1;
        }
    });
    $scope.$watch('quotation.currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/PurchaseQuote/getExchangeRate', newValue).success(function(datas) {               
                $scope.quotation.exchangeRate = datas.code;             
            }).error(function(data) {

            });
        }
    });
    $scope.currencyList =[];
    $http.get('app/portTariff/currency').success(function(datas) {
        if (datas.success) {
            $scope.currencyList = datas.lPortTariffBean;
        }
    }).error(function(data) {

    });
   
    $scope.addRow = function(tables) {

        var table = {
            select : '',
            service : '',
            pol : '',
            pod : '',
            subValidfroms : '',
            subValidTos : '',
            portList:[],
            termsofshipment:'FIFO',
            rowheader : [],
            customer:'',
            sailingDt:'',
            portCode:'',
            //portListOrigin:[]
        };
        tables.chargesDetails.push(table);
        var len = tables.chargesDetails.length;

        var ln = len - 1;
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surchargeDefault;

                hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container,false);
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                $('#subValidToDate' + ln).on("dp.change", function(e) {
                    var from = $('#subValidfrom' + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $('#subValidTo' + ln).val('')
                    }

                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                })
                $('#subValidfromDate' + ln).on("dp.change", function(e) {
                    var to = $('#subValidTo' + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $('#subValidfrom' + ln).val('');
                    }

                });
                $("#subValidToDate"+ ln).on("dp.change", function(e) {
                    $scope.quotation.charges[0].chargesDetails[0].subValidTos = $('#subValidTo'+ ln).val();
                });
                
                $("#subValidfromDate"+ ln).on("dp.change", function(e) {
                    $scope.quotation.charges[0].chargesDetails[0].subValidfroms = $('#subValidfrom'+ ln).val();
                });
            }
        }).error(function(data) {

        });
        }).error(function(data) {

        });
        

    };
    
    $scope.functiondata=function(){
        $scope.id = $stateParams.quotationNo;
        if($scope.id!=undefined && $scope.id !=null && $scope.id!=''){
            
           
          $scope.editdata();
          $scope.edit=true;
        }else{
            $scope.edit=false;
            $scope.dropdownvalues();
        }
    }
    $scope.functiondata();
    $scope.onSave = function(quotationForm) {
        
        if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.save(quotationForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
 $scope.onUpdate = function(transQuotForm) {
        
        if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.update(quotationForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
    $scope.save = function() {
        var quotation = $scope.quotation;
        var saveBlock=false;
            angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;
                row.subValidfroms = $('#subValidfrom' + index).val();
                row.subValidTos = $('#subValidTo' + index).val();
                if(!saveBlock){
                    if(row.handson!=null && row.handson!= undefined && row.handson.length>0){
                        for(var it=0;it<$scope.quotation.charges[0].chargesDetails.length;it++){
                            if(it!=index  
                                    && $scope.quotation.charges[0].chargesDetails[index].pol==$scope.quotation.charges[0].chargesDetails[it].pol 
                                    && $scope.quotation.charges[0].chargesDetails[index].pod==$scope.quotation.charges[0].chargesDetails[it].pod){
                                saveBlock=true;
                                break;
                            }
                        }
                    } else if(row.handson==null && row.handson== undefined){
                        saveBlock=true;
                     //   break;
                    }
                   
                }else{
                    logger.logError("Please check charges list/ port pairs");
                }
                
            });
            
            
		var invalid = false;
		var msg = '';

		angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {

			angular.forEach($scope.quotation.charges[0].chargesDetails, function(subrow, subindex) {
				if (subindex != index) {
					if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.termsofshipment == row.termsofshipment
						&& subrow.service == row.service && subrow.subValidfroms == row.subValidfroms && subrow.subValidTos == row.subValidTos) {
						msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
						invalid = true;
						saveBlock = true;
					}
				}
			});

		});
		if (invalid) {
			logger.logError(msg);
			return false;
		}

            if(!saveBlock){
                debugger
                $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                console.log(quotation);
                $http.post('app/PurchaseQuote/saveQuotation', $scope.quotation).success(function(data) {
                    if (data.success == true) {
                        if($scope.files.length>0){
                            
                            
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                            });
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                            console.log(data)
                                }else{
                                    logger.logSuccess("Data Saved Successfully");
                                    $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                                }}else{
                                    logger.logError("Error Please Try Again");  
                                }
                 

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Same port pair available!");
            }

        }

    
    $scope.update = function() {
        var quotation = $scope.quotation;
        
        var validRemarks="";
        var invoicecheck=false;
        var sailingDt="",polinvoice="";
       
            angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;           
                row.subValidfroms = $('#subValidfrom' + index).val();
                row.subValidTos = $('#subValidTo' + index).val();
                validRemarks = validRemarks + " V.F :"+row.subValidfroms +" ,V.T :"+row.subValidTos;
                
                if(index>0){
                    validRemarks=validRemarks+" / ";
                }
                
                if (row.sailingDt != null && row.sailingDt != undefined && row.sailingDt != '') {
                    var fromDate = row.sailingDt;
                    var toDate = row.subValidTos;
                    var from = fromDate.split("/");
                    var to = toDate.split("/");
                    toDate = new Date(to[2], to[1] - 1, to[0]);
                    fromDate = new Date(from[2], from[1] - 1, from[0]);
                    if (toDate < fromDate) {
                        invoicecheck = true;
                        sailingDt = row.sailingDt;
                        polinvoice = row.pol + "-" + row.pod;
                    }
                }
            });
            
            
		var invalid = false;
		var msg = '';
		var saveBlock = false;

		angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {

			angular.forEach($scope.quotation.charges[0].chargesDetails, function(subrow, subindex) {
				if (subindex != index) {
					if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.termsofshipment == row.termsofshipment 
					&& subrow.service == row.service && subrow.subValidfroms == row.subValidfroms && subrow.subValidTos == row.subValidTos) {
						msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
						invalid = true;
						saveBlock = true;
					}
				}
			});

		});
		if (invalid) {
			logger.logError(msg);
			return false;
		}

            

            $scope.quotation.quotationNo = $stateParams.quotationNo;

            $scope.quotation.validRemarks = validRemarks;
            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            if (invoicecheck) {

                ngDialog.openConfirm({
                    template :

                    ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + '  Estimate already approved with valid date (' + sailingDt + ') for port pair ' + polinvoice + '.Do you like to make this quotation as invalid? ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                    plain : true,
                    scope : $scope
                }).then(function(value) {
                   
                    $http.post('app/PurchaseQuote/deleteQuotation', $scope.quotation.quotationNo).success(function(data) {

                        if (data == true) {
                            logger.logSuccess("Invalid Quotation Successfully");
                            $location.path("/quotation/list")
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }, function(reject) {
                    console.log(reject);

                });
            
            }else{
           
           if(!saveBlock){
            $http.post('app/PurchaseQuote/updateQuotation ', $scope.quotation).success(function(data) {
                if (data.success == true) {
                    if($scope.files.length>0){
                        
                        
                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                        $.ajax({
                            type : "POST",
                            url : "app/Quotation/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                        });
                        logger.logSuccess("Data Updated Successfully");
                        $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                        console.log(data)
                            }else{
                                logger.logSuccess("Data Updated Successfully");
                                $location.path('/purchaseQuote/view/' + data.lQuotationBean[0].quotationNo);
                            }}else{
                                logger.logError("Error Please Try Again");  
                            }
                
                

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
				} else {
					logger.logError("Same Port Pair Available");
				}
			}
        }
    
    function hideActivePapers(index, handsontable, data, container,approve) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL"],
            colWidths : [ 300, 80, 80, 80, 80, 80, 80, 100],
            
            columns : [ {
               
                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.00",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.00",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : ["NIL"],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : true,

            afterChange : function(changes, source) {
                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {

                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }
                }

            },cells : function(r, c, prop) {
                var cellProperties = {};
//                var rowObj = $("#" + handsontable + "" + index).handsontable('getData')
                var hott = this.instance;

//                for (var key in localStorage){
//                    console.log(key)
//                 }
//                var tmpKey = localStorage.getItem("key");
//                if(tmpKey==null){
//                    localStorage.setItem($stateParams.quotationNo+$scope.quotation.charges[0].chargesDetails[index].pol+$scope.quotation.charges[0].chargesDetails[index].pod,'');
//                }
                if($scope.quotation.charges[0].chargesDetails[index].disabled) {
                    var isExists = false;
                    
                    if($scope.quotation.charges[0].chargesDetails[index].approvedCharges.indexOf(hott.getDataAtCell(r,0))>=0 ){
                           cellProperties.readOnly = true;
                    } else{
                        cellProperties.readOnly = false;
                    }

                    
//                    $.ajax({
//                        type : "GET",
//                        url : 'app/PurchaseQuote/checkRateForPortPair?qtNo='+$stateParams.quotationNo+'&pol='+$scope.quotation.charges[0].chargesDetails[index].pol+'&pod='+$scope.quotation.charges[0].chargesDetails[index].pod+'&chrg='+hott.getDataAtCell(r,0),
//                        data : "",
//                        async: false,
//                        contentType: false,
//                        processData: false,
//                        success : function(response) {
//                            if(response){
//                                cellProperties.readOnly = true;
////                                console.log('qtNo='+$stateParams.quotationNo+'&pol='+$scope.quotation.charges[0].chargesDetails[index].pol+'&pod='+$scope.quotation.charges[0].chargesDetails[index].pod+'&chrg='+hott.getDataAtCell(r,0)+"-"+response)
//                            }
//                            else{
//                                cellProperties.readOnly = false;
////                                console.log('qtNo='+$stateParams.quotationNo+'&pol='+$scope.quotation.charges[0].chargesDetails[index].pol+'&pod='+$scope.quotation.charges[0].chargesDetails[index].pod+'&chrg='+hott.getDataAtCell(r,0)+"-"+response)
//                            }
//                        }           
//                    });
                }else{
                    ///
                }
                
                 
                
                
//                if (hot.getData()[r][c] === null || hot.getData()[r][c] === undefined) {
//                    cellProperties.readOnly = true;
//                  }
//                if(typeof rowObj!="undefined"){
//                    for(var i=0;i<){
//                        
//                    }
//                    if(viewModifyLoadingSummaryHandson.getData()[row]['flag'] === '1' && col !=0) { 
//                        cellProperties.readOnly = true; 
////                        cellProperties.renderer = firstRowRenderer; 
//                        } 
//                    }
                
                
//                var cellProperties = {}; 
//                var rowObj =
//                     viewModifyLoadingSummaryHandson.getData()[row]; 
//                if(typeof rowObj!="undefined"){ 
//                    var rowObj = viewModifyLoadingSummaryHandson.getData()[row]; 
//                    if(typeof rowObj!="undefined"){
//                        if(viewModifyLoadingSummaryHandson.getData()[row]['flag'] === '1' && col !=0) { 
//                            cellProperties.readOnly = true; cellProperties.renderer = firstRowRenderer; 
//                            } 
//                        } 
//                    }
                    
//                    return cellProperties;
                return cellProperties;
            }

        });

    }
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.chargesDetails = $scope.tablerow;
    };

    $scope.cancel = function() {
        $location.path("/purchaseQuote/list").search({'quotationNo': $stateParams.quotationNo});;

    };

});
app.controller('tableCtrl', function($scope, $http, $filter, logger) {
    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].service', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/Quotation/getServicePort', newValue).success(function(data) {
                $scope.quotation.charges[0].chargesDetails[$scope.$index].portList = data;
            }).error(function(data) {

            });
        } else {

        }

    });
    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var pod = $scope.quotation.charges[0].chargesDetails[$scope.$index].pod;
            if (pod != null && pod != '' && pod != undefined && pod != '') {
                if (pod == newValue) {
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].pol = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                var colHeaderList=$("#handson"+$scope.$index).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + pod + ")";
                    $("#handson" + $scope.$index).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }
            }
        }else{
            
        }
    });
    
    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].pod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var pol = $scope.quotation.charges[0].chargesDetails[$scope.$index].pol;
            if (pol != null && pol != '' && pol != undefined && pol != '') {
                if (pol == newValue) {
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].pod = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                var colHeaderList=$("#handson"+$scope.$index).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + pol+ '-' + newValue  + ")";
                    $("#handson" + $scope.$index).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }
            }
        }else{
            
        }
    });
});




app.controller('PurchaseQuoteViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
    var quotation = $stateParams.quotationNo;

    $scope.lQuotationobj = [];
    $http.post('app/PurchaseQuote/viewQuotationDetails', quotation).success(function(data) {
        console.log(data);
        $scope.lQuotationobj = data.lQuotationBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.print = function() {
        var url = 'app/PurchaseQuote/print?quotationNo=' + quotation;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }
    $scope.saveAs = function() {
        $location.path("/purchaseQuote/copy/" + quotation);
    }
    $scope.cancel = function() {
        $location.path("/purchaseQuote/list").search({'quotationNo': $stateParams.quotationNo});;

    };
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
    
    
    $scope.approveEdit = function() {
        
        $http.get('app/PurchaseQuote/editRequestapprove?quotation='+quotation).success(function(data) {
            
            if(data.errorMessage == null){
                
                logger.logSuccess("Approved Successfully");
                $location.path("/purchaseQuote/list").search({'quotationNo': $stateParams.quotationNo});

            }
            else{
                
                logger.logError(data.errorMessage);

            }
        
        });
    };
    
    $scope.rejectEdit = function() {
        
        $http.get('app/PurchaseQuote/editRequestreject?quotation='+quotation).success(function(data) {
            
            if(data.success==true){
                
                logger.logSuccess("Rejected Successfully");
                $location.path("/purchaseQuote/list").search({'quotationNo': quotation});

            }
            
        });
    };
    
    
    
});

app.controller('mailForEditQutApprovalAlertCtrl', function($scope, $rootScope, $http, logger,$localStorage,$timeout, $log, ngDialog, $modal, $location, $filter, utilsService, $window, QuotationRetriever,$controller,$injector,sharedProperties,toaster) {


    
    
    $scope.sendApprovalMail = function() {
        
        
        $http.post('app/PurchaseQuote/sendMailForRequest', $rootScope.qutNumber).success(function(data) {
            
            if(data.sucess=true){
                
                logger.logSuccess("Request send successfully");
                ngDialog.close();

            }
            
        });
        
    }
    
    
    $scope.closeAlert = function() {
       
        ngDialog.close();
        
    }
 



});


