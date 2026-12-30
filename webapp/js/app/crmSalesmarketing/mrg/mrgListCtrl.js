'use strict';
app.controller('mrgListCtrl', function($scope, $timeout, $stateParams,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog,QuotationService,utilsService,toaster ) {
    $scope.custCategoryList = [];
    $scope.quotation = [];
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.mlomaster = [];
    $scope.portiso = [];
    $scope.quotation = {
        quotationNo : '',
        mloshtname : '',
        validFrom : '',
        pod : '',
        pol : '',
        mlo : '',
        validTo : '',
        payerList : [],
        payerCode : '',
        isactive : true,
        poliso : '',
        podiso : '',
        sectorcompany:'',
        verify:'',
        validCreated :'',
        termsofshipment:'',
        mloCategory:'',
        custCategory:''
    };
    $scope.pol='';
    $scope.pod='';
    $scope.mloshtname='';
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
    $scope.downloadFile = function() {
        $("#tbPdfExport").bind('click', function() {
            // alert('clicked');

        });
        $('#tbPdfExport').simulateClick('click');
    }

    $scope.downloadbulkFile = function() {
        $("#tbbulkExport").bind('click', function() {
            // alert('clicked');

        });
        $('#tbbulkExport').simulateClick('click');
    }
    $scope.downloadbulkFileNew = function() {
        $("#tbbulkExportNewCRR").bind('click', function() {
            // alert('clicked');

        });
        $('#tbbulkExportNewCRR').simulateClick('click');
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

    $scope.add = function() {
    	localStorage.setItem('mrgBeanObj',JSON.stringify($scope.mrgBean));
        $state.go('app.crm.mrg.add',{tenantid:$stateParams.tenantid});
    };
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
    $scope.openBulkFileModalNew = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'quotationbulkfileuploadNew',
                scope : $scope
            });
        }

    }
    $scope.openBulkAttachement=function(quotation){
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });
        if(obj!=undefined && obj!=null && obj.length!=0){
            $scope.bulkquotation=obj;
            $scope.quotationfileattach=quotation;
            var isOpenModal = true;

            if (isOpenModal) {
                ngDialog.close();
                ngDialog.open({
                    template : 'bulkquotationFileattched',
                    scope : $scope
                });
            }
        }else{
            logger.logError("Please select Tariff to attachfiles");
        }
       

    
    }
    
    $rootScope.uploadbulkAttachedFileUpload = function() {
        ngDialog.close();        
        for(var i=0;i<$scope.bulkquotation.length;i++){       
        var frmData = new FormData();
        frmData.append("file", $scope.excelfile);
        frmData.append("quotation", $scope.bulkquotation[i].quotationNo);
        if($scope.bulkquotation[i].quotationNo==$scope.bulkquotation[$scope.bulkquotation.length-1].quotationNo){
            $.ajax({
                type : "POST",
                url : "app/qTariff/saveuploadfile",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                                  
                    logger.logSuccess("File attached successfully");
                    
                }
            });
        }else{
            $.ajax({
                type : "POST",
                url : "app/qTariff/saveuploadfile",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                  
                }
            });
        }
      
        
        }
    }
    $scope.editfileUpload=function(quotation){
        $scope.quotationfileattach=quotation;
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'quotationFileattched',
                scope : $scope
            });
        }

    
    }
    
    $scope.sendMail = function(QuotationNo) {

        if (QuotationNo.indexOf('QT') == -1) {
            $http.post('app/qTariff/sendMail', QuotationNo).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess("Mail sent Successfully");
                } else {
                    logger.logError("Unable to sent mail");
                }
            }).error(function(data) {
                logger.logError("Unable to sent mail");
            });
        } else {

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
                    url : "app/qTariff/uploadfile",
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
    $rootScope.uploadAttachQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $rootScope.uploadAttachedFileUpload = function() {
        ngDialog.close();        

        var frmData = new FormData();
        frmData.append("file", $scope.excelfile);
        frmData.append("quotation", $scope.quotationfileattach);
        $.ajax({
            type : "POST",
            url : "app/qTariff/saveuploadfile",
            data : frmData,
            contentType : false,
            processData : false,
            success : function(result) {
                logger.logSuccess("File attached successfully");
            }
        });
    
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
                    url : "app/qTariff/bulkuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $("#tbResultExport").bind('click', function() {

                        });
                        $('#tbResultExport').simulateClick('click');

                        if (result.success) {
                            logger.logSuccess(result.message);
//                            $scope.getTranslationList();
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }

    $rootScope.uploadBulkQuotaionFileUploadNew = function() {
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
                    url : "app/qTariff/bulkuploadfileNewCRR",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $("#tbResultExportNew").bind('click', function() {

                        });
                        $('#tbResultExportNew').simulateClick('click');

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
        minDate : "01/01/2015"
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $('#validCreatedDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
      $scope.generateSel('pol_id');
    $scope.generateSel('pod_id');
    $scope.generateSel('sector_id');
    $scope.generateSel('mloshortname_id');
    /*
     * $('#validFrom').datetimepicker({ format : 'DD/MM/YYYY', pickTime : false,
     * minDate: "01/01/2015" }); $('#validTo').datetimepicker({ format :
     * 'DD/MM/YYYY', pickTime : false, minDate: "01/01/2015" });
     */

    $('#quotationNo').selectivity({
        ajax : {
            url : 'app/qTariff/getMRG',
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

    $scope.getQuotaion = function(value) {

        $http.post('app/qTariff/selectQuoation', value).success(function(data) {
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
    $scope.getTranslationListUtil = function(limit, offset) {
        var url = 'app/tariff/list?limit=' + limit + '&offset=' + offset;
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

    $scope.getDropdownvalue = function() {

        $scope.mloList = [];
        $scope.payerList = [];
        $scope.port = [];
        $http.get('app/qTariff/getPayer').success(function(datas) {
            $scope.payerList = datas;
        }).error(function(data) {
        });
        
        $scope.custCategoryList=[{id:'CAT_A',text:'CAT A'},{id:'CAT_B_NVOCC',text:'CAT B NVOCC'},{id:'CAT_B_MLO',text:'CAT B MLO'},{id:'CAT_C_SPL',text:'CAT C SPL'},
            {id:'CAT_C',text:'CAT C'}];

  

        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
        }).error(function(data) {

        });
        $http.get('app/qTariff/getMloMasterAll').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
            $scope.cleardata('mloshortname_id');
            $http.get('app/TransQuotSel/getPort').success(function(datas) {
                $scope.port = datas;
                $scope.cleardata('pol_id');
                $scope.cleardata('pod_id');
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
     
       
        }).error(function(data) {

        });
    
          
        }).error(function(data) {

        });
    }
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
            sector:'',
            custCategory:''
        };
        $scope.cleardata('pol_id');
        $scope.cleardata('pod_id');
        $scope.cleardata('sector_id');
        $scope.cleardata('mloshortname_id');
        $scope.pol='';
        $scope.pod='';
        $scope.mloshtname='';
        $scope.sector='';
        $scope.getTranslationList();
        QuotationService.setObject($scope.quotation);
    }
    
    $scope.companyList=[];
    $scope.verifyList=[];
    $scope.getCompanyData = function() {
        var data = {};
        data["id"] = "C0001";
        data["text"] = "Dubai";
        $scope.companyList.push(data);
        data = {};
        data["id"] = "C0003";
        data["text"] = "Singapore";
        $scope.companyList.push(data);
        
          data = {};
        data["id"] = "Y";
        data["text"] = "YES";
        $scope.verifyList.push(data);
        data = {};
        data["id"] = "N";
        data["text"] = "NO";
        $scope.verifyList.push(data);

    }
    $scope.getCompanyData();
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
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
  $scope.excelexport=function(quotation){
        
     
        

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
            termsofshipment:'',
            validCreated:'',
            sector:'',
            custCategory:''
        };

        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        quotation.validCreated = $('#validCreated').val();
        if (quotation.payerCode != '' && quotation.payerCode != null)
            $scope.searchObject.payerCode = quotation.payerCode;
        
        if (quotation.custCategory != '' && quotation.custCategory != null)
            $scope.searchObject.custCategory = quotation.custCategory;

       

        if ($("#quotationNo .selectivity-single-select-input").val() == '') {
            $scope.searchObject.quotationNo = '';
        } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
            $scope.searchObject.quotationNo = quotation.quotationNo;
       
        
            $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
            $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
            $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
            $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");


        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
        
       

        if (quotation.poliso != '' && quotation.poliso != null)
            $scope.searchObject.poliso = quotation.poliso
        if (quotation.podiso != '' && quotation.podiso != null)
            $scope.searchObject.podiso = quotation.podiso
            
            
            
            if (quotation.verify != '' && quotation.verify != null)
                $scope.searchObject.verifyflag = quotation.verify

            if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
                $scope.searchObject.sectorcompany = quotation.sectorcompany;
            
            if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                    $scope.searchObject.termsofshipment = quotation.termsofshipment;
                    
                    if (quotation.validCreated != '' && quotation.validCreated != null)
                        $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                    
                   
                
                
                var d = new Date();
                var n = d.getMinutes();
                var s = d.getSeconds();
                var mon=Number(d.getMonth())+1;
                var day=d.getDate();
                var yr=d.getFullYear();
                var ms=d.getMilliseconds();
                
               
                
          $scope.filename="Quotation"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
                
          $scope.searchObject.filename="Quotation"+day+""+mon+""+yr+""+n+""+s+""+ms;
        $scope.searchObject.isactive = $scope.quotation.isactive;
        QuotationService.setObject($scope.searchObject);
        
        $http.post('app/qTariff/excelexport', $scope.searchObject).success(function(data) {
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
  
  
  
  $scope.excelexportTHC=function(quotation){
      
      
      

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
          termsofshipment:'',
          validCreated:'',
          sector:'',
          custCategory:''
      };

      quotation.validFrom = $('#validFrom').val();
      quotation.validTo = $('#validTo').val();
      quotation.validCreated = $('#validCreated').val();
      if (quotation.payerCode != '' && quotation.payerCode != null)
          $scope.searchObject.payerCode = quotation.payerCode;
      
      if (quotation.custCategory != '' && quotation.custCategory != null)
          $scope.searchObject.custCategory = quotation.custCategory;

     

      if ($("#quotationNo .selectivity-single-select-input").val() == '') {
          $scope.searchObject.quotationNo = '';
      } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
          $scope.searchObject.quotationNo = quotation.quotationNo;
     
      
          $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
          $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
          $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
          $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");


      if (quotation.validTo != '' && quotation.validTo != null)
          $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

      if (quotation.validFrom != '' && quotation.validFrom != null)
          $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
      
     

      if (quotation.poliso != '' && quotation.poliso != null)
          $scope.searchObject.poliso = quotation.poliso
      if (quotation.podiso != '' && quotation.podiso != null)
          $scope.searchObject.podiso = quotation.podiso
          
          
          
          if (quotation.verify != '' && quotation.verify != null)
              $scope.searchObject.verifyflag = quotation.verify

          if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
              $scope.searchObject.sectorcompany = quotation.sectorcompany;
          
          if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                  $scope.searchObject.termsofshipment = quotation.termsofshipment;
                  
                  if (quotation.validCreated != '' && quotation.validCreated != null)
                      $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                  
                 
              
              
              var d = new Date();
              var n = d.getMinutes();
              var hr = d.getHours();
              var s = d.getSeconds();
              var mon=Number(d.getMonth())+1;
              var day=d.getDate();
              var yr=d.getFullYear();
              var ms=d.getMilliseconds();
              
             
              
        $scope.filename="Quotation_THC_"+day+"_"+mon+"_"+yr+"_"+hr+"_"+n+"_"+s+"_"+ms+".xlsx";
              
        $scope.searchObject.filename="Quotation_THC_"+day+"_"+mon+"_"+yr+"_"+hr+"_"+n+"_"+s+"_"+ms;
      $scope.searchObject.isactive = $scope.quotation.isactive;
      QuotationService.setObject($scope.searchObject);
      
      $http.post('app/qTariff/excelexportTHC', $scope.searchObject).success(function(data) {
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

  
  //excel export exportTariff
  
  $scope.exportTariff=function(quotation){

      $scope.searchObject = {
          quotationNo : '',
          validFrom : '',
          pod : '',
          pol : '',
          validTo : '',
          isactive : true,
          poliso : '',
          podiso : '',
          validCreated:'',
      };

      quotation.validFrom = $('#validFrom').val();
      quotation.validTo = $('#validTo').val();
      quotation.validCreated = $('#validCreated').val();

      if ($("#quotationNo .selectivity-single-select-input").val() == '') {
          $scope.searchObject.quotationNo = '';
      } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
          $scope.searchObject.quotationNo = quotation.quotationNo;
     
      
          $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
          $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");


      if (quotation.validTo != '' && quotation.validTo != null)
          $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

      if (quotation.validFrom != '' && quotation.validFrom != null)
          $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
      
     

      if (quotation.poliso != '' && quotation.poliso != null)
          $scope.searchObject.poliso = quotation.poliso
      if (quotation.podiso != '' && quotation.podiso != null)
          $scope.searchObject.podiso = quotation.podiso
          
                  if (quotation.validCreated != '' && quotation.validCreated != null)
                      $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                  
              var d = new Date();
              var n = d.getMinutes();
              var s = d.getSeconds();
              var mon=Number(d.getMonth())+1;
              var day=d.getDate();
              var yr=d.getFullYear();
              var ms=d.getMilliseconds();
              
        $scope.filename="Tariff_GNL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
              
        $scope.searchObject.filename="Tariff_GNL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
      $scope.searchObject.isactive = $scope.quotation.isactive;
      QuotationService.setObject($scope.searchObject);
      
      $http.post('app/qTariff/exportTariff', $scope.searchObject).success(function(data) {
          $('#exportXl1').remove();
          $('.excel').append('<div id="exportXl1"></div>');
                  var file='<a id="tbExcelExport1" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
              
                 $('#exportXl1').append(file);
                 $("#tbExcelExport1").bind('click', function() {
                 });
                 $('#tbExcelExport1').simulateClick('click');
         
      }).error(function(data) {
          logger.logError("Error Please Try Again");
      });
  
      
  }
  
  $scope.excelexportAll=function(quotation){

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
          termsofshipment:'',
          validCreated:'',
          sector:'',
          custCategory:''
      };

      quotation.validFrom = $('#validFrom').val();
      quotation.validTo = $('#validTo').val();
      quotation.validCreated = $('#validCreated').val();
      if (quotation.payerCode != '' && quotation.payerCode != null)
          $scope.searchObject.payerCode = quotation.payerCode;
      
      if (quotation.custCategory != '' && quotation.custCategory != null)
          $scope.searchObject.custCategory = quotation.custCategory;

     

      if ($("#quotationNo .selectivity-single-select-input").val() == '') {
          $scope.searchObject.quotationNo = '';
      } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
          $scope.searchObject.quotationNo = quotation.quotationNo;
     
      
          $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
          $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
          $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
          $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");


      if (quotation.validTo != '' && quotation.validTo != null)
          $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

      if (quotation.validFrom != '' && quotation.validFrom != null)
          $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
      
     

      if (quotation.poliso != '' && quotation.poliso != null)
          $scope.searchObject.poliso = quotation.poliso
      if (quotation.podiso != '' && quotation.podiso != null)
          $scope.searchObject.podiso = quotation.podiso
          
          
          
          if (quotation.verify != '' && quotation.verify != null)
              $scope.searchObject.verifyflag = quotation.verify

          if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
              $scope.searchObject.sectorcompany = quotation.sectorcompany;
          
          if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                  $scope.searchObject.termsofshipment = quotation.termsofshipment;
                  
                  if (quotation.validCreated != '' && quotation.validCreated != null)
                      $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                  
                 
              
              
              var d = new Date();
              var n = d.getMinutes();
              var s = d.getSeconds();
              var mon=Number(d.getMonth())+1;
              var day=d.getDate();
              var yr=d.getFullYear();
              var ms=d.getMilliseconds();
              
             
              
        $scope.filename="QuoteAllCharges.xlsx";
              
        $scope.searchObject.filename="QuoteAllCharges.xlsx";
      $scope.searchObject.isactive = $scope.quotation.isactive;
      QuotationService.setObject($scope.searchObject);
      
      $http.post('app/qTariff/excelexportAll', $scope.searchObject).success(function(data) {
          $('#exportXl1').remove();
          $('.excel').append('<div id="exportXl1"></div>');
                  var file='<a id="tbExcelExport1" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
              
                 $('#exportXl1').append(file);
                 $("#tbExcelExport1").bind('click', function() {
                 });
                 $('#tbExcelExport1').simulateClick('click');
         
      }).error(function(data) {
          logger.logError("Error Please Try Again");
      });
  
      
  }

    $scope.search = function(quotation) {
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
            sector:'',
            custCategory:''
        };

        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        quotation.validCreated = $('#validCreated').val();
        $scope.rowCollection = [];
        if (quotation.payerCode != '' && quotation.payerCode != null)
            $scope.searchObject.payerCode = quotation.payerCode;
        
        if (quotation.custCategory != '' && quotation.custCategory != null)
            $scope.searchObject.custCategory = quotation.custCategory;

        

        if ($("#quotationNo .selectivity-single-select-input").val() == '') {
            $scope.searchObject.quotationNo = '';
        } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
            $scope.searchObject.quotationNo = quotation.quotationNo;
       
        
        $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
        $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
        $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
        $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");

        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
        if (quotation.validCreated != '' && quotation.validCreated != null)
            $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');

        if (quotation.poliso != '' && quotation.poliso != null)
            $scope.searchObject.poliso = quotation.poliso
        if (quotation.podiso != '' && quotation.podiso != null)
            $scope.searchObject.podiso = quotation.podiso
            if (quotation.verify != '' && quotation.verify != null)
                $scope.searchObject.verifyflag = quotation.verify

            if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
                $scope.searchObject.sectorcompany = quotation.sectorcompany
          
                if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                    $scope.searchObject.termsofshipment = quotation.termsofshipment
                
                  
        $scope.searchObject.isactive = $scope.quotation.isactive;
        QuotationService.setObject($scope.searchObject);
        console.log($scope.searchObject);
        $scope.rowCollection = [];
        $http.post('app/qTariff/searchMRG', $scope.searchObject).success(function(data) {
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
        var url = 'app/qTariff/MRGlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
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
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
        $scope.userID=comdatas.userId;
    }).error(function(datas){
        logger.logError("Error");
    });
    $scope.getDropdownvalue();

    $scope.deleteconfirm = function() {

        ngDialog.close();
        var myURL = '';

            myURL = 'app/qTariff/deleteQuotation?quotationNo=' + $scope.quotationNo + '&qppid=' + $scope.qppId;
        $http({
            url : myURL,
            data : $scope.quotationNo,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if (data == true) {
                var tableData = $scope.rowCollection;
                $scope.result = [];

                angular.forEach($scope.rowCollection, function(row, idx) {
                    if (row.quotationNo == $scope.quotationNo && row.qpp_id == $scope.qppId) {
                        $scope.rowCollection.splice(idx, 1);// $scope.result.push(row);
                    }

                });
                // $scope.rowCollection = $scope.result;
                logger.logSuccess("Invalid Tariff Successfully");
            } else {
                logger.logError("Error in Delete Tariff!");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete Tariff!");
        });
    }
    /** ********Add,Edit and Delete******** */
    $scope.quotationNo = '';
    $scope.deleteRow = function(quotationNo, qpp_id, index) {
        $scope.quotationNo = quotationNo;
        $scope.qppId = qpp_id;
        ngDialog.open({
            template : 'tariffinvaild',
            scope : $scope
        });
    };
    
    $scope.deleteconfirm = function() {

        ngDialog.close();
        var myURL = '';

            myURL = 'app/qTariff/deleteMRG?quotationNo=' + $scope.quotationNo + '&qppid=' + $scope.qppId;
        $http({
            url : myURL,
            data : $scope.quotationNo,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if (data == true) {
                var tableData = $scope.rowCollection;
                $scope.result = [];

                angular.forEach($scope.rowCollection, function(row, idx) {
                    if (row.quotationNo == $scope.quotationNo && row.qpp_id == $scope.qppId) {
                        $scope.rowCollection.splice(idx, 1);// $scope.result.push(row);
                    }

                });
                // $scope.rowCollection = $scope.result;
                logger.logSuccess("Invalid Tariff Successfully");
            } else {
                logger.logError("Error in Delete Tariff!");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete Tariff!");
        });
    }
    
    $scope.verifiedRow =function(){
        logger.logError('Tariff already verified');
    }
    
    $scope.verifyRow = function(flag,quotationNo,objTranslationItem) {
        $scope.quotationNo = quotationNo;
        ngDialog.openConfirm({
            template :
            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to verify the Tariff?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) { 
            $http.post('app/qTariff/verifyflag?quotationNo='+quotationNo+'&flag='+flag).success(function(data) {
                objTranslationItem.verifyflag=flag
          logger.logSuccess("flag Updated Successfully");

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        });
    };
    
    $scope.SendTariff = function(quotation) {
        ngDialog.close();
        ngDialog.open({
            template : 'tariffMailTemplate',
            scope : $scope
        });
    };
    

        $scope.SendMailTariffConfirm = function() {
        var quotation = $scope.quotation;
        var mailCheck = $scope.checkEmailId($scope.quotation.custEmailId);
        if (mailCheck) {
            $scope.searchObject = {
                quotationNo : '',
                validFrom : '',
                pod : '',
                pol : '',
                validTo : '',
                isactive : true,
                poliso : '',
                podiso : '',
                validCreated : '',
                custEmailId : ''
            };

            quotation.validFrom = $('#validFrom').val();
            quotation.validTo = $('#validTo').val();
            quotation.validCreated = $('#validCreated').val();

            if ($("#quotationNo .selectivity-single-select-input").val() == '') {
                $scope.searchObject.quotationNo = '';
            } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
                $scope.searchObject.quotationNo = quotation.quotationNo;

            $scope.searchObject.pol = $scope.checkundefined($scope.pol) ? '' : $scope.pol.join("','");
            $scope.searchObject.pod = $scope.checkundefined($scope.pod) ? '' : $scope.pod.join("','");

            if (quotation.validTo != '' && quotation.validTo != null)
                $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

            if (quotation.validFrom != '' && quotation.validFrom != null)
                $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');

            if (quotation.poliso != '' && quotation.poliso != null)
                $scope.searchObject.poliso = quotation.poliso
            if (quotation.podiso != '' && quotation.podiso != null)
                $scope.searchObject.podiso = quotation.podiso

            if (quotation.validCreated != '' && quotation.validCreated != null)
                $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');

            $scope.searchObject.custEmailId = $scope.quotation.custEmailId;
            $scope.searchObject.isactive = $scope.quotation.isactive;
            
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon = Number(d.getMonth()) + 1;
            var day = d.getDate();
            var yr = d.getFullYear();
            var ms = d.getMilliseconds();

            $scope.filename = "Tariff_GNL" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

            $scope.searchObject.filename = "Tariff_GNL" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms+".xlsx";
            $scope.searchObject.isactive = $scope.quotation.isactive;
            QuotationService.setObject($scope.searchObject);

            $http.post('app/qTariff/sendTariffMail', $scope.searchObject).success(function(data) {
                if(data.success){
                    logger.logSuccess("Mail Sent Successfully!");
                    ngDialog.close();
                }
            }).error(function(data) {
                logger.logError("Unable to send! Please Try Later!");
            });
        } else {
            logger.logError("Email Ids not in valid format, Please provide in comma separated");
        }
    }
    
    $scope.checkEmailId = function(MailIds)
    {
        var emails = MailIds;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            financeemails = emails.split(';').join(',');
            financeemails = financeemails.split(':').join(',');
            financeemails = financeemails.split('\n').join(',');
            financeemails = financeemails.split(' ').join('');
            financeemails = financeemails.split(',,').join(',');
            var emailArray = financeemails.split(",");
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Email Ids not ended properly!")
             }
         else
             {
             var a = true;
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 if (a) {
                     a = checkEmail(check);
                 }
             }
             return a;
             
             }  
         }
    }
    
    function checkEmail(email) {
       var regExp =  /^[-_a-zA-Z0-9,]+(\.[-_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-zA-Z]{2,5})$/;
        var test = regExp.test(email);
        if(test)
            return true;
        else
            {
            logger.logError("Please correct the email " + email );
            return false;
            }
    } 
    
    $scope.addMode = false;
    $scope.addData = function() {
         $location.path("/marketing/mrg/add");
    };
    $scope.view = function(quotationNo) {
        $location.path("/marketing/mrg/view/" + quotationNo);
    }

    $scope.editRowBtn = function(quotationNo) {
        $state.go('app.crm.mrg.edit',{quotationNo});

        //$location.path("/marketing/mrg/edit/" + quotationNo);
    }

    $scope.copyRow = function(quotationNo) {
        $location.path("/strtariff/copy/" + quotationNo);
    }
    $scope.bulkModification = function(quotationNo) {
         $location.path("/strtariff/bulkmodify");
    }
    $scope.setData = function(obj) {
        if (angular.isDefined(obj)) {
            $('#validFrom').val(obj.validFrom);
            $('#validTo').val(obj.validTo);
            $scope.quotation.validFrom = obj.validFrom;
            $scope.quotation.validTo = obj.validTo;
            $scope.quotation.mloshtname = obj.mloshtname;
            $scope.quotation.sector = obj.sector; 
            $scope.quotation.pol = obj.pol;
            $scope.quotation.pod = obj.pod;            
            $('#pol_id').multiselect('select',$scope.checkundefined(obj.pol)?'':obj.pol.split("','").map(function(e) {return 'string:' + e}));
            $('#pod_id').multiselect('select',$scope.checkundefined(obj.pod)?'':obj.pod.split("','").map(function(e) {return 'string:' + e}));
            $('#sector_id').multiselect('select',$scope.checkundefined(obj.sector)?'':obj.sector.split("','").map(function(e) {return 'string:' + e}));
            $('#mloshortname_id').multiselect('select',$scope.checkundefined(obj.mloshtname)?'':obj.mloshtname.split("','").map(function(e) {return 'string:' + e}));            
            $scope.pol = $scope.checkundefined(obj.pol)?[]:obj.pol.split("','");
            $scope.pod =$scope.checkundefined(obj.pod)?[]:obj.pod.split("','");
            $scope.sector =$scope.checkundefined(obj.sector)?[]:obj.sector.split("','");
            $scope.mloshtname =$scope.checkundefined(obj.mloshtname)?[]:obj.mloshtname.split("','");
            $scope.quotation.payerCode = obj.payerCode;
            $scope.quotation.isactive = obj.isactive;
            $("#quotationNo .selectivity-single-select-input").val(obj.quotationNo);
            $scope.quotation.quotationNo = obj.quotationNo;
            $scope.quotation.isactive = obj.isactive;
            $scope.quotation.sectorcompany= obj.sectorcompany;
            $scope.quotation.poliso = obj.poliso;
            $scope.quotation.verify = obj.verify;
            $scope.quotation.podiso = obj.podiso;
            $scope.quotation.termsofshipment = obj.termsofshipment;
        }
    }
    $rootScope.$on('$stateChangeStart', function(event, toState, toParams, fromState, fromParams) {

        if (toState.url.indexOf("quotation") != -1 || fromState.url.indexOf("quotation") != -1) {
            if (angular.isDefined($('#validFrom').val())) {
                $scope.quotation.validFrom = $('#validFrom').val();
            }
            if (angular.isDefined($('#validTo').val())) {
                $scope.quotation.validTo = $('#validTo').val();
            }

        } else {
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
                sectorcompany:'',
                verify:'',
                termsofshipment:''

            };
            QuotationService.setObject($scope.quotation);
        }
    })
    $scope.quotation = {
        quotationNo : '',
        mloshtname : '',
        validFrom : '',
        pod : '',
        pol : '',
        validTo : '',
        payerCode : '',
        isactive : true,
        sectorcompany:'',
        verify:'',
        termsofshipment:''

    };

    $scope.getData = function() {

        var obj = QuotationService.getObject();

        if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '')
                || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || 
                (angular.isDefined(obj.pol) && obj.pol != '') || (angular.isDefined(obj.pod) && obj.pod != '') || 
                (angular.isDefined(obj.validTo) && obj.validTo != '') || (angular.isDefined(obj.payerCode) && obj.payerCode != '')
               || (angular.isDefined(obj.poliso) && obj.poliso != '') || (angular.isDefined(obj.podiso) && obj.podiso != '')) {

            $scope.setData(obj);
            $scope.search($scope.quotation);
        } else {
            $scope.getTranslationList();
            QuotationService.setObject($scope.quotation);
        }

    };
    $scope.getData();

    $scope.bulkprint = function(quotation) {

        var mlo = '';
        if ($scope.quotation.mloshtname != undefined && $scope.quotation.mloshtname != '') {

            var obj = $filter('filter')($scope.defaultdata, {
                id : $scope.quotation.mloshtname
            }, true);

            if (obj != undefined && obj.length > 0) {
                mlo = obj[0].mloShortName
            }
        }
        $scope.quotation.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
        $scope.quotation.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
        $scope.quotation.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
        $scope.quotation.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");
        $scope.quotation.validFrom = $('#validFrom').val();
        $scope.quotation.validTo = $('#validTo').val();
        if ($("#quotationNo .selectivity-single-select-input").val() == '') {
            $scope.quotation.quotationNo = '';
        } else if (quotation.quotationNo != '' && quotation.quotationNo != null) {
            $scope.quotation.quotationNo = quotation.quotationNo;
        }

        var url = 'app/qTariff/bulkprint?quotationNo=' + $scope.quotation.quotationNo + '&mloshtname=' + mlo + '&validFrom=' + $scope.quotation.validFrom + '&pod=' + $scope.quotation.pod + '&pol=' + $scope.quotation.pol + '&mlo=' + $scope.quotation.mlo + '&validTo=' + $scope.quotation.validTo + '&payerCode=' + $scope.quotation.payerCode + '&isactive=' + $scope.quotation.isactive;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }
    
    
    


    // excel

    // $scope.hideAddIcon=true;
    // $scope.hideEditIcon=true;

    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });
        $scope.hideUploadIcon = true;
    };

    $rootScope.uploadFile = function(element) {

        console.log("excel file");
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.closeFileDialog = function() {
		ngDialog.close();
		$scope.hideUploadIcon = false;
    };

    $rootScope.uploadMRG = function(actionFlag) {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            $('.LoadingIndicator').show();
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
       // for (var i = 0; i < fName.length; i++) {
            if (fName[fName.length - 1] == "XLS" || fName[fName.length - 1] == "xls" ||  fName[fName.length - 1] == "XLSX" ||  fName[fName.length - 1] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("actionFlag",actionFlag);
                $.ajax({
                    type : "POST",
                    url : "app/qTariff/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            if(result.message!=undefined && result.message!='' && result.message.includes('credit customer')){
                                toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                                ngDialog.openConfirm({
                                    template :

                                    ' <div class="modal-header">ERROR</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +result.message+ '  <div class="modal-footer">' +

                                    '    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>' + '  </div>',                  
                                    plain : true,
                                    scope : $scope
                                })
                                $('.LoadingIndicator').hide();
                                $scope.hideUploadIcon = false;
                            }else{
                                $scope.errorData =  result.message;
                                logger.logSuccess("File Uploaded Successfully");
                                    ngDialog.open({
                                        template : 'uploadAlertModal',
                                        scope : $scope,
                                        showClose: false
                                    });        
                                     $('.LoadingIndicator').hide();
                                     $scope.hideUploadIcon = false;
                                }
                            
                        } else {
//                            logger.logError(result.message);
                            toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                            $scope.uploadFailAlertModalMsg =result.message; 
                            ngDialog.open({
                                template : 'uploadFailAlertModal',
                                scope : $scope,
                                showClose: false
                            });
                             $('.LoadingIndicator').hide();
                             $scope.hideUploadIcon = false;
                        }

                    }

                });
            } else {
          logger.logError('Please upload file in .xls format')
          $scope.hideUploadIcon = false;
}

       // }
      
      }else{
          logger.logError('Please choose a file !');
      }
    }
          
    
    $scope.closeErrorDialog = function() {
        ngDialog.close();
    }


});

