'use strict';
app.factory('sharedDataService', function() {

	  var store = {
	      oldMRGData: null,
	      // SFS floor rates, keyed by CRR row index
	      sfsRateData: {}
	  };

	  return {

	      setOldMRGData: function(data) {
	          store.oldMRGData = data;
	      },

	      getOldMRGData: function() {
	          return store.oldMRGData;
	      },

	      setSfsRateData: function(rowIndex, data) {
	          store.sfsRateData[rowIndex] = data;
	      },

	      getSfsRateData: function(rowIndex) {
	          return store.sfsRateData[rowIndex];
	      },

	      getAllSfsRateData: function() {
	          return store.sfsRateData;
	      },

	      clearSfsRateData: function() {
	          store.sfsRateData = {};
	      }
	  };

	});

app.factory('CustRateRetriever', function($http, $q, $timeout) {
    var CustRateRetriever = new Object();

    CustRateRetriever.getQuotation = function(i) {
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

    return CustRateRetriever;
});

app.controller('customerRateReqListCtrl', function($scope, $rootScope,$timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window, CustRateRetriever,CustRateReqService) {

    $scope.quotation = [];
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.serviceList = [];
    $scope.itemsByPage = 150;
	$scope.mlomaster = [];

	// Get today's date
	let today = new Date();

	// Set the date to the first day of the current month
	today.setDate(1);

	// Set the date to the previous month
	today.setMonth(today.getMonth() - 1);

	// Set the date to the first day of the previous month
	today.setDate(1);

	// Get the day, month, and year separately
	let day = today.getDate();
	let month = today.getMonth() + 1; // Adding 1 because months are zero-indexed
	let year = today.getFullYear();

	// Format day and month to have leading zeros if necessary
	day = day < 10 ? '0' + day : day;
	month = month < 10 ? '0' + month : month;

	// Form the date in DD/MM/YYYY format
	let previousMonthFirstDay = `${day}/${month}/${year}`;
	console.log(previousMonthFirstDay);
    
    $scope.quotation = {
        quotationNo : '',
        mloshtname : '',
        validFrom : previousMonthFirstDay,
        pod : '',
        pol : '',
        mlo : '',
        validTo : '',
        payer : '',
        status:'',
        select:true,
        sectorcompany:'',
        poliso : '',
        podiso : '',
        isactive : true,
        service : '',
        	quotationType:'',
            projVolume:'',
            voyage:'',
            vessel:'',
            teus:''
    };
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
    
    $scope.quotationTypeList = [];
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
    
    $scope.selectAll = false;

 // Select only currently displayed rows
 $scope.toggleAllDisplayed = function () {
     angular.forEach($scope.displayedCollection, function (row) {
         row.select = $scope.selectAll;
     });
 };

 // Keep header checkbox in sync
 $scope.syncSelectAllDisplayed = function () {
     $scope.selectAll =
         $scope.displayedCollection.length > 0 &&
         $scope.displayedCollection.every(function (row) {
             return row.select === true;
         });
 };
    
    $scope.getQuotationType();
    
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.downloadbulkFile=function(){
        $("#tbbulkExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbbulkExport').simulateClick('click');
    }
    $scope.downloadbulkFileNew=function(){
        $("#tbbulkExportNew").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbbulkExportNew').simulateClick('click');
    }

    $scope.generateSel('poliso_id');
    $scope.generateSel('podiso_id');
     $scope.generateSel('serviceid');
     
	$http.get('app/commonUtility/getSectorList').success(function(datas) {
		$scope.serviceList = datas;
		 $scope.cleardata('serviceid');
	}).error(function(datas) {
	});
    
    $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
        $scope.portiso = datas;
        $scope.cleardata('poliso_id');
        $scope.cleardata('podiso_id');
        $http.get('app/commonUtility/companyName').success(function(datas) {
            $scope.companydetails = datas;
        var obj = CustRateReqService.getObject();        
        
        if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '') || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || (angular.isDefined(obj.pol) && obj.pol != '') 
                || (angular.isDefined(obj.pod) && obj.pod != '') || (angular.isDefined(obj.validTo) && obj.validTo != '') 
                 || (angular.isDefined(obj.podiso) && obj.podiso != '')  || (angular.isDefined(obj.poliso) && obj.poliso != '')
                || (angular.isDefined(obj.service) && obj.service != '') ) {
            $scope.setData(obj);
            $scope.search($scope.quotation);
        }
    }).error(function(data) {

    });
    $scope.companydetails={};
   
        
    }).error(function(datas) {
 });
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
        $scope.userDetails=comdatas;
    }).error(function(datas){
        logger.logError("Error");
    });
    $scope.statusList=[];
    $scope.getStatus = function() {
        var data = {};
        data["id"] = "WAITING";
        data["text"] = "WAITING";
        $scope.statusList.push(data);
        data = {};
        data["id"] = "ACCEPTED";
        data["text"] = "ACCEPTED";
        $scope.statusList.push(data);
        data = {};
        data["id"] = "REJECTED";
        data["text"] = "REJECTED";
        $scope.statusList.push(data);
        
        

    }
    $scope.getStatus();
    $scope.companyList=[];
    $scope.getCompanyData = function() {
        var data = {};
        data["id"] = "C0001";
        data["text"] = "Dubai";
        $scope.companyList.push(data);
        data = {};
        data["id"] = "C0003";
        data["text"] = "Singapore";
        $scope.companyList.push(data);
    }
    $scope.getCompanyData();

    /*$scope.bulkmodified=function(){
        $location.path('/customerRateRequest/bulkmodified');
    }*/

    $scope.bulkModification = function() {
         $location.path("/customerRateRequest/bulkmodify");
    }
    
    $scope.mloshtname = '';
    $scope.mloname = '';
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
 $scope.view = function(quotationNo) {
         if (quotationNo.indexOf('RRT') == '-1') {
            $location.path("/customerRateRequest/view/" + quotationNo);
        } else {
            $location.path("/tscustRateRequest/view/" + quotationNo);
        }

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
                template : 'custratereqbulkfileupload',
                scope : $scope
            });
        }

    }
    $scope.openBulkFileModalNew = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'custratereqbulkfileuploadNew',
                scope : $scope
            });
        }

    }
    $scope.sendBulkMail=function(){
       var obj = $filter('filter')($scope.rowCollection, {
            select :  true
        },true);
       
       if(obj==undefined || obj==null || obj.length==0 ){
           logger.logError("Please select atleast one Rate Req to send mail")
       }else{
           var isOpenModal = true;
        $scope.sendmaildata=obj;
           if (isOpenModal) {
               ngDialog.close();
               ngDialog.open({
                   template : 'custratereqbulkMail',
                   scope : $scope
               });
           }
            
       }
       
    }
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    $rootScope.bulkMail = function(emailid) {
        var msg="";
        if($scope.checkundefined(emailid)){
            msg=msg+"<li>EMAIL :Field is required.</li>";
        }else{           
            var emarr=emailid.split(",");
            var re = /^[_a-zA-Z0-9]+(\.[_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-z]{2,4})$/;
            angular.forEach(emarr, function(e, index) {    
                if (e.trim()  == '' || $scope.checkundefined(e.trim().match(re)) || e.trim().match(re).length==0)
                {
                    msg=msg+"<li>"+e+ " - Email format wrong.Please enter a valid email address..</li>";
                    
                }
            });          
         
        }
        
        if(!$scope.checkundefined(msg)){
          logger.logError(msg);
        }else{
            $scope.input={
                    lQuotationBean: $scope.sendmaildata,
                    emailids:emailid
            }
            $http.post('app/customerRateRequest/sendBulkMail', $scope.input).success(function(datas) {
               
                if(datas.success==true){
                    logger.logSuccess("Mail Sent Successfully");
                }else{
                    logger.logError(datas.message);
                }
                ngDialog.close();
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
          
        }
    }
    $rootScope.uploadbulkQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $rootScope.uploadBulkQuotaionFileUpload = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
//        fName = fileExtension.split(".");
        var lastDotIndex = fileExtension.lastIndexOf("."); // Finds the last dot
        fName = fileExtension.substring(lastDotIndex + 1).split("."); // Extracts everything after the last dot
        for (var i = 0; i < fName.length; i++) {
            if (fName[i].toUpperCase() == "XLS" || fName[i].toUpperCase() == "XLSX") {
                var frmData = new FormData();
                $('.LoadingIndicator').show();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/customerRateRequest/bulkuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $('.LoadingIndicator').hide();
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
    $rootScope.uploadBulkQuotaionFileUploadNew = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
       //        fName = fileExtension.split(".");
        var lastDotIndex = fileExtension.lastIndexOf("."); // Finds the last dot
        fName = fileExtension.substring(lastDotIndex + 1).split("."); // Extracts everything after the last dot
        for (var i = 0; i < fName.length; i++) {
            if (fName[i].toUpperCase() == "XLS" || fName[i].toUpperCase() == "XLSX") {
                var frmData = new FormData();
                $('.LoadingIndicator').show();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/customerRateRequest/bulkuploadfileNew",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $('.LoadingIndicator').hide();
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
    $scope.excel = function() {
        var quotation=$scope.quotation;
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();
        $scope.searchObject = {
                quotationNo : '',
                mloshtname : '',
                validFrom : '',
                pod : '',
                pol : '',
                mlo : '',
                validTo : '',
                payerCode : '',
                status:'',
                filename:'',
                type:'RR',
                select:'',
                sectorcompany:'',
                poliso : '',
                podiso : '',
                isactive : true,
                service : '',
                quotationType:'',
                projVolume:'',
                voyage:'',
                vessel:'',
                teus:''
            };

        $scope.filename = "CustomerRateReq" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

        $scope.searchObject.filename = "CustomerRateReq" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;

        
            quotation.validFrom = $('#validFrom').val();
            quotation.validTo = $('#validTo').val();
            $scope.searchObject.status=quotation.status

          
            if (quotation.mloshtname != '' && quotation.mloshtname != null)
                $scope.searchObject.mloshtname = quotation.mloshtname;

            if (quotation.quotationNo != '' && quotation.quotationNo != null)
                $scope.searchObject.quotationNo = quotation.quotationNo;

            if (quotation.pod != '' && quotation.pod != null)
                $scope.searchObject.pod = quotation.pod;

            if (quotation.pol != '' && quotation.pol != null)
                $scope.searchObject.pol = quotation.pol;

            if (quotation.payer != '' && quotation.payer != null)
                $scope.searchObject.payerCode = quotation.payer;

            if (quotation.validTo != '' && quotation.validTo != null)
                $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

            if (quotation.validFrom != '' && quotation.validFrom != null)
                $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
            
            if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
                $scope.searchObject.sectorcompany = quotation.sectorcompany;
                      
          /*  if (quotation.poliso != '' && quotation.poliso != null)
                $scope.searchObject.poliso = quotation.poliso;

            if (quotation.podiso != '' && quotation.podiso != null)
                $scope.searchObject.podiso = quotation.podiso;*/
            
            $scope.searchObject.podiso =$scope.checkundefined($scope.podiso)?'':$scope.podiso.join("','");
            $scope.searchObject.poliso =$scope.checkundefined($scope.poliso)?'':$scope.poliso.join("','");
            $scope.searchObject.service =$scope.checkundefined($scope.service)?'':$scope.service.join("','");
            
                $scope.searchObject.isactive = quotation.isactive;
                CustRateReqService.setObject($scope.searchObject);
        $http.post('app/customerRateRequest/excelexport', $scope.searchObject).success(function(datas) {
            $('#exportXl').remove();
            $('.excelfile').append('<div id="exportXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    
    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $rootScope.uploadQuotaionFileUpload = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        //        fName = fileExtension.split(".");
        var lastDotIndex = fileExtension.lastIndexOf("."); // Finds the last dot
        fName = fileExtension.substring(lastDotIndex + 1).split("."); // Extracts everything after the last dot
        for ( var i = 0; i < fName.length; i++) {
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
    $rootScope.closeThisDialogNew = function() {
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
$scope.quotationDropDown=function(){
    
    $('#quotationNo').selectivity({
        ajax : {
            url : 'app/customerRateRequest/getQuotation',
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
        showSearchInputInDropdown : false,
        placeholder : ' ',
        templates : {
            resultItem : function(item) {
                return (

                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'

                );
            }
        }
    });
    
}
    $scope.quotationDropDown();
    $('#quotationNo').on('selectivity-selected', function(obj) {
        $scope.quotation.quotationNo = obj.id;
    });

    $scope.getTranslationListUtil = function(limit, offset) {
        var limit=1000;
        var offset=0;
        var url = 'app/customerRateRequest/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                //forloop...time to ms
                for(var i =0;i<data.lQuotationBean.length;i++){
                    var dateSplitted = data.lQuotationBean[i].quotatondt.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lQuotationBean[i].quotatondt1=ms;
                }
                console.log(data);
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

            //$scope.rowCollection = $scope.rowCollection.concat(data.lQuotationBean);
            $scope.rowCollection = angular.copy(data.lQuotationBean);
            
            console.log($scope.rowCollection);

        }
    };
    
    $scope.getTranslationListUtil();
    console.log($scope.rowCollection);

    $scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.quotation.mloshtname='';
            $('#mloshortname_id .selectivityId').click();
        }
        else if(obj=='POL'){
            $scope.quotation.pol='';
            $('#pol_id .selectivityId').click();
        }
        else if(obj=='POD'){
            $scope.quotation.pod='';
            $('#pod_id .selectivityId').click();
        }
        else if(obj=='PAYER'){
            $scope.quotation.payerCode='';
            $('#payer_id .selectivityId').click();
        }else if(obj=='ContainerType'){
            $scope.quotation.containerType='';
            $('#containerType_id .selectivityId').click();
        }else if(obj=='containerTypeBilling'){
            $scope.quotation.containerTypeBilling = '';
            $('#containerType_id_Billing .selectivityId').click();
        }else if (obj == 'SLOTTYPE') {
            $scope.quotation.subslot = '';
            $('#subslot_id .selectivityId').click();
        }else if (obj == 'CURRENCY') {
            $scope.quotation.currencyCode = '';
            $('#currency_id .selectivityId').click();
        }
        else if (obj == 'quotationType') {
            $scope.quotation.quotationType = '';
            $('#currency_id .selectivityId').click();
        }
        else if (obj == 'voyage') {
            $scope.quotation.voyage = '';
            $('#currency_id .selectivityId').click();
        }
        else if (obj == 'vessel') {
            $scope.quotation.vessel = '';
            $('#currency_id .selectivityId').click();
        }
       
    }
        $scope.resetData = function() {
            $scope.quotation = {
                quotationNo : '',
                mloshtname : '',
                validFrom : previousMonthFirstDay,
                pod : '',
                pol : '',
                mlo : '',
                validTo : '',
                payerCode : '',
                sectorcompany:'',
                poliso:'',
                podiso:'',
                isactive : true, 
                service : '' ,
                quotationType:'',
                projVolume:'',
                voyage:'',
                vessel:'',
                teus:''
            };
            $scope.podiso='';
            $scope.poliso='';
            $scope.service = '';
            $scope.cleardata('poliso_id');
            $scope.cleardata('podiso_id');
			$scope.cleardata('serviceid');
			CustRateReqService.setObject($scope.quotation);
          $scope.getTranslationList();
            $("#quotationNo .selectivity-single-select-input").val('');

        }
    $scope.getDropdownvalue = function() {

        $scope.mlomastershortname = [];
        var templist = [];
        $scope.payerList = [];
        $http.get('app/commonUtility/mlomaster').success(function(datas) {
            $scope.mlomastershortname = datas.commonUtilityBean;
            $scope.defaultdata = angular.copy($scope.mlomastershortname);

            angular.forEach($scope.defaultdata, function(list, index) {
                var text = list.text;
                list.id = list.id;
                list.text = text + '-' + list.id;
                templist.push(list);
            });
            $scope.mlomastershortname = templist;

        }).error(function(data) {

        });
        
      /*  $http.get('app/commonUtility/mlomaster').success(function(datas) {
            $scope.mlomastershortname = datas.commonUtilityBean;
            $scope.defaultdata = angular.copy($scope.mlomastershortname);

            angular.forEach($scope.defaultdata, function(list, index) {
                var text = list.id;
                list.id = list.text;
                list.text = text;
                templist.push(list);
            });
            $scope.mlomaster = templist;

        }).error(function(data) {

        });*/

        $scope.$watch('quotation.mloshtname', function(newValue, oldValue) {
            if (newValue != '') {
                var list = angular.copy(newValue);
                $scope.mloname = list.text;

            } else {
                $scope.mloname = '';
            }
        });
        $scope.$watch('quotation.mlo', function(newValue, oldValue) {
            if (newValue != '') {
                var list = angular.copy(newValue);
                $scope.mloshtname = list.text;

            } else {
                $scope.mloshtname = '';
            }
        });

        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;

        }).error(function(data) {

        });

        $http.get('app/customerRateRequest/polport').success(function(datas) {
            $scope.polPort = datas.commonUtilityBean;

         
        }).error(function(data) {

        });
        
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

        }).error(function(data) {

        });
    }
    
    $scope.voyageList = [];
    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                // $scope.voyageList=[];
                $scope.voyageList = datas;
                // $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.quotation.voyage = '';
        }

    });
    
    $scope.vesselList = [];

    $http.get('app/TransQuot/getVessel').success(function(datas) {
        $scope.vesselList = datas;
    }).error(function(data) {

    });
    
    $scope.$watch("quotation.quotationType", function (newVal, oldVal) {

	    if (newVal !== "ONEOFF") {
	        $scope.quotation.vessel = ''; // reset vessel
	        $scope.quotation.voyage = '';
	    }

	});
    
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
            status:'',
            sectorcompany:'',
            poliso:'',
            podiso:'',
            isactive : true, 
            service : '',
            quotationType:'',
            projVolume:'',
            voyage:'',
            vessel:'',
            teus:''
        };

        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        $scope.searchObject.status=quotation.status

        $scope.rowCollection = [];
        if (quotation.mloshtname != '' && quotation.mloshtname != null)
            $scope.searchObject.mloshtname = quotation.mloshtname;

        if (quotation.quotationNo != '' && quotation.quotationNo != null)
            $scope.searchObject.quotationNo = quotation.quotationNo;

        if (quotation.pod != '' && quotation.pod != null)
            $scope.searchObject.pod = quotation.pod;

        if (quotation.pol != '' && quotation.pol != null)
            $scope.searchObject.pol = quotation.pol;

        if (quotation.payer != '' && quotation.payer != null)
            $scope.searchObject.payerCode = quotation.payer;

        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');

        if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
            $scope.searchObject.sectorcompany = quotation.sectorcompany;
        
       /* if (quotation.poliso != '' && quotation.poliso != null)
            $scope.searchObject.poliso = quotation.poliso;

        if (quotation.podiso != '' && quotation.podiso != null)
            $scope.searchObject.podiso = quotation.podiso;
        */
        $scope.searchObject.podiso =$scope.checkundefined($scope.podiso)?'':$scope.podiso.join("','");
        $scope.searchObject.poliso =$scope.checkundefined($scope.poliso)?'':$scope.poliso.join("','"); 
        $scope.searchObject.service =$scope.checkundefined($scope.service)?'':$scope.service.join("','");
        
            $scope.searchObject.isactive = quotation.isactive;
            $scope.searchObject.quotationType = quotation.quotationType;
            $scope.searchObject.voyage = $scope.quotation.voyage;
            $scope.searchObject.vessel = $scope.quotation.vessel;
            
            CustRateReqService.setObject($scope.searchObject);
        $http.post('app/customerRateRequest/searchQuoation', $scope.searchObject).success(function(data) {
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
    
      $scope.setData = function(obj) {
        debugger;
        if (angular.isDefined(obj)) {
            $('#validFrom').val(obj.validFrom);
            $('#validTo').val(obj.validTo);
            $scope.quotation.validFrom = obj.validFrom;
            $scope.quotation.validTo = obj.validTo;
            $scope.quotation.mloshtname = obj.mloshtname;
            $scope.quotation.sector = obj.sector; 
            $scope.quotation.pol = obj.pol;
            $scope.quotation.pod = obj.pod; 
             $scope.quotation.isactive = obj.isactive;
            $("#quotationNo .selectivity-single-select-input").val(obj.quotationNo);
            $scope.quotation.quotationNo = obj.quotationNo;
            $scope.quotation.isactive = obj.isactive;
             $scope.quotation.poliso = obj.poliso;
             $scope.quotation.podiso = obj.podiso;
             $scope.quotation.sectorcompany = obj.sectorcompany;
             $scope.quotation.status=obj.status
             
             $('#poliso_id').multiselect('select',$scope.checkundefined(obj.poliso)?'':obj.poliso.split("','").map(function(e) {return 'string:' + e}));
             $('#podiso_id').multiselect('select',$scope.checkundefined(obj.podiso)?'':obj.podiso.split("','").map(function(e) {return 'string:' + e}));  
              $('#serviceid').multiselect('select',$scope.checkundefined(obj.service)?'':obj.service.split("','").map(function(e) {return 'string:' + e}));            
             $scope.poliso = $scope.checkundefined(obj.poliso)?[]:obj.poliso.split("','");
             $scope.podiso =$scope.checkundefined(obj.podiso)?[]:obj.podiso.split("','");
             $scope.service =$scope.checkundefined(obj.service)?[]:obj.service.split("','");
            
             
         }
    }
    

    $scope.getTranslationList = function() {
        console.log('inside');
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        var start = new Date().getTime();
         var obj = CustRateReqService.getObject();    
        
         if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '') || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || (angular.isDefined(obj.pol) && obj.pol != '') 
                || (angular.isDefined(obj.pod) && obj.pod != '') || (angular.isDefined(obj.validTo) && obj.validTo != '') 
                 || (angular.isDefined(obj.podiso) && obj.podiso != '')  || (angular.isDefined(obj.poliso) && obj.poliso != '')
                 || (angular.isDefined(obj.service) && obj.service != '') ) {

            $scope.setData(obj);
            $scope.search($scope.quotation);
        } else {
	
        var url = 'app/customerRateRequest/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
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
        
        }
        console.log($scope.quotation);
    };

    $scope.getTranslationList();
  
    
    $scope.getData = function() {

        var obj = CustRateReqService.getObject();        
      
        if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '') || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || (angular.isDefined(obj.pol) && obj.pol != '') 
                || (angular.isDefined(obj.pod) && obj.pod != '') || (angular.isDefined(obj.validTo) && obj.validTo != '') 
                 || (angular.isDefined(obj.podiso) && obj.podiso != '')  || (angular.isDefined(obj.poliso) && obj.poliso != '')
                 || (angular.isDefined(obj.service) && obj.service != '') ) {

            $scope.setData(obj);
            $scope.search($scope.quotation);
        } else {
//            $scope.getTranslationList();
            CustRateReqService.setObject($scope.quotation);
        }

    };
    $scope.getData();

    $scope.getDropdownvalue();

    /** ********Add,Edit and Delete******** */

    $scope.deleteRow = function(quotationNo, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/customerRateRequest/deleteCustomerRateReq';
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
                    $scope.result = [];
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.quotationNo != quotationNo) {
                            $scope.result.push(row);
                        }

                    });
                    $scope.rowCollection = $scope.result;
                    logger.logSuccess("Customer Request Deleted Successfully");
                } else {
                    logger.logError("Error in Delete Quotation!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Request!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.addMode = false;
    $scope.addData = function() {
        $location.path("/customerRateRequest/add" , {}, { reload: true });
    };

    $scope.addCustReqData = function() {
        $location.path("/customerRateRequest/custAdd" , {}, { reload: true });
         
    };
	$scope.copyRow = function(quotationNo) {
		if (quotationNo.indexOf('RRT') == '-1') {
			$location.path("/customerRateRequest/copy/" + quotationNo);
		} else {
			$location.path("/tscustRateRequest/copy/" + quotationNo);
		}
	}
	$scope.editRowBtn = function(quotationNo) {
		if (quotationNo.indexOf('RRT') == '-1') {
			$location.path("/customerRateRequest/edit/" + quotationNo, {}, { reload: true });
		} else {
			$location.path("/tscustRateRequest/edit/"+quotationNo, {}, { reload: true });
		}

	}
	
   
    $scope.addQuotation = function(quotationNo) {
        $location.path("/customerRateRequest/addQuotation/" + quotationNo , {}, { reload: true });
    }

    $scope.custView = function(quotationNo) {
        if (quotationNo.indexOf('RRT') == '-1') {
			$location.path('/customerRateRequest/resView/' + quotationNo , {}, { reload: true });
		} else {
			$location.path("/tscustRateRequest/viewres/"+quotationNo, {}, { reload: true });
		}
    }
});

app.controller('customerRateReqBulkModifyCtrl', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {


    $scope.port = [];
    $scope.mloMasterList = [];
    $scope.payerList = [];
    $scope.sectorList = [];
    $scope.podList =[];
    $scope.polList =[];
    $scope.quotation = {
        mloshtname : '',
        sector : '',
        pol : '',
        pod : '',
        payerCode : '',
        validTo : ''
    }
    $scope.cancel = function() {
        $location.path("/customerRateRequest/list");

    };
    $scope.quotationDropDown=function(){
        
        $('#quotationNo').selectivity({
            ajax : {
                url : 'app/customerRateRequest/getQuotation',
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
            showSearchInputInDropdown : false,
            placeholder : ' ',
            templates : {
                resultItem : function(item) {
                    return (

                    '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'

                    );
                }
            }
        });
        
    }
    $scope.quotationDropDown();

    $scope.quotationTypeList=[];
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
   /* data = {};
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
    $scope.quotationTypeList.push(data);  */

    $scope.companyList=[];
    $scope.getCompanyData = function() {
        var data = {};
        data["id"] = "C0001";
        data["text"] = "Dubai";
        $scope.companyList.push(data);
        data = {};
        data["id"] = "C0003";
        data["text"] = "Singapore";
        $scope.companyList.push(data);
    }
    $scope.getCompanyData();
    
    $('#quotationNo').on('selectivity-selected', function(obj) {
        $scope.quotation.quotationNo = obj.id;
    });

    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#poliso").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#podiso").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    
    $scope.portList = [];
    $scope.portiso = [];
    $scope.dropdown = function() {
        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
            $timeout(function() {
                $('#poliso').multiselect('deselectAll', false);
                $('#poliso').multiselect('updateButtonText');
                $("#poliso").multiselect('rebuild');

            }, 2, false);

            $timeout(function() {
                $('#podiso').multiselect('deselectAll', false);
                $('#podiso').multiselect('updateButtonText');
                $("#podiso").multiselect('rebuild');

            }, 2, false);
        }).error(function(data) {

        });
        $http.get('app/customerRateRequest/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;
            angular.forEach(datas.lQuotationBean, function(value, key) {
                $scope.portList.push(value.id);
            });

            $timeout(function() {
                $('#pol').multiselect('deselectAll', false);
                $('#pol').multiselect('updateButtonText');
                $("#pol").multiselect('rebuild');

            }, 2, false);

            $timeout(function() {
                $('#pod').multiselect('deselectAll', false);
                $('#pod').multiselect('updateButtonText');
                $("#pod").multiselect('rebuild');

            }, 2, false);

        }).error(function(data) {

        });
        

        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;
            angular.forEach(datas.lQuotationBean, function(value, key) {
                $scope.portList.push(value.id);
            });

            $timeout(function() {
                $('#pol').multiselect('deselectAll', false);
                $('#pol').multiselect('updateButtonText');
                $("#pol").multiselect('rebuild');

            }, 2, false);

            $timeout(function() {
                $('#pod').multiselect('deselectAll', false);
                $('#pod').multiselect('updateButtonText');
                $("#pod").multiselect('rebuild');

            }, 2, false);

        }).error(function(data) {

        });
        $http.get('app/customerRateRequest/polport').success(function(datas) {
            
            $scope.polList = datas.commonUtilityBean; 

        }).error(function(data) {

        });
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloMasterList = datas.lQuotationBean;
       
        }).error(function(data) {

        });
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

        }).error(function(data) {

        });
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
    }
    $scope.dropdown();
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
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    });
    $('#validtilldate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false    
    }) ;
    $('#validtill').val(today);
    $scope.validtill=today;
    $("#validtilldate").on("dp.change", function(e) {       
        
        var to =e.date._i.d+"/"+(e.date._i.M+1)+"/"+e.date._i.y;
        if(e.date._i.d+1<10 && e.date._i.M+1<10){
            to ="0"+e.date._i.d+"/0"+(e.date._i.M+1)+"/"+e.date._i.y;
        }else if(e.date._i.M+1<10){
            to =e.date._i.d+"/0"+(e.date._i.M+1)+"/"+e.date._i.y;
        }else if(e.date._i.d+1<10){
            to ="0"+e.date._i.d+"/"+(e.date._i.M+1)+"/"+e.date._i.y;
        }
        $scope.validtill=to;
          angular.forEach($scope.rowCollection, function(bean, idx) {      
              $('#subValidTo' + idx).val(to)
            bean.endDate = $scope.validtill;        
           
        });
       

    });
    
    $scope.selectAll=function(selectall){
            
            angular.forEach($scope.rowCollection, function(row, index) {
             
                if(row.jv){
                    row.select=selectall;
                }       
                
            });
    }
    $scope.hdrremarks='';
    $scope.changedtheremarks=function(hdrremarks){
        if(hdrremarks!=undefined && hdrremarks!=null && hdrremarks!=''){
            angular.forEach($scope.rowCollection, function(row, index) {             
                row.remarks=hdrremarks; 
                });            
        }      
    }
 
    $scope.selectone=function(obj){
        var obj1 = $filter('filter')($scope.rowCollection, {
             select :  true
         },true);
     
         
        if(obj!=undefined && obj1.length==$scope.rowCollection.length ){
            $scope.selectall=true;
        }else{
            $scope.selectall=false;
        }
 }
    $scope.type='';
$scope.rowCollection=[];

$scope.companydetails={};
$http.get('app/commonUtility/companyName').success(function(datas) {
    $scope.companydetails = datas;
}).error(function(datas) {
});

    $scope.createnewQuote = function(value) {

        $scope.quotation.validTo = $('#validTo').val();
        $scope.type = value;
        $scope.quotation.typeupdate = value;
        $scope.quotation.pol = '';
        $scope.quotation.pod = '';
        $scope.quotation.poliso = '';
        $scope.quotation.podiso = '';
        if ($scope.pol != undefined && $scope.pol != '' && $scope.pol.length > 0) {
            $scope.quotation.pol = $scope.pol.join("','");
        }

        if ($scope.pod != undefined && $scope.pod != '' && $scope.pod.length > 0) {
            $scope.quotation.pod = $scope.pod.join("','");
        }

        if ($scope.poliso != undefined && $scope.poliso != '' && $scope.poliso.length > 0) {
            $scope.quotation.poliso = $scope.poliso.join("','");
        }

        if ($scope.podiso != undefined && $scope.podiso != '' && $scope.podiso.length > 0) {
            $scope.quotation.podiso = $scope.podiso.join("','");
        }

        $http.post('app/customerRateRequest/selectQuoation', $scope.quotation).success(function(datas) {
            $scope.rowCollection = datas.lQuotationBean;
            $timeout(function() {
                angular.forEach($scope.rowCollection, function(bean, idx) {
                    if (bean.invoiceDt != undefined && bean.invoiceDt != '' && bean.invoiceDt != null) {
                        $('#subValidToDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,
                            minDate : bean.invoiceDt
                        });
                        $('#subValidfromDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,
                            minDate : bean.invoiceDt
                        });
                        // $('#subValidfrom'+idx).prop( "disabled", true );
                        // $('#subValidTo'+idx).prop( "disabled", true );
                    } else {
                        $('#subValidToDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,

                        });
                        $('#subValidfromDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,

                        });
                    }

                });

            }, 1000);

        }).error(function(data) {

        });
    }
    $scope.saveNewQuot=function(){
        angular.forEach($scope.rowCollection, function(bean, idx) {

            bean.startDate = $('#subValidfrom' + idx).val();
            bean.endDate = $('#subValidTo' + idx).val();

        });
        var obj = $filter('filter')($scope.rowCollection, {
            select : true,
            jv : true
        },true);

        if (obj.length > 0 && $scope.type == 'createnewQuote') {
            $scope.obj = {
                "lQuotationBean" : obj
            };
            $http.post('app/customerRateRequest/createnewQuote', $scope.obj).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess(datas.message);
                    $scope.rowCollection = [];
                } else {
                    logger.logError(datas.message);
                }
            }).error(function(data) {

            });

        } else if (obj.length > 0 && $scope.type == 'extendquote') {

            $scope.obj = {
                "lQuotationBean" : obj
            };
            var invoicecheck = false;
            var validtildate=false;
            var quotation="";
            var invoiceDt = "";
            var polinvoice = "";
            var quotationNo = "";
            angular.forEach($scope.rowCollection, function(row, idx) {
                if (row.select == true) {                     
                    var fromDate = row.validFrom;
                    var toDate = row.endDate;
                    var from = fromDate.split("/");
                    var to = toDate.split("/");
                    toDate = new Date(to[2], to[1] - 1, to[0]);
                    fromDate = new Date(from[2], from[1] - 1, from[0]);
                    if (toDate < fromDate) {
                        validtildate = true; 
                        quotation=row.quotationNo;
                    }
                }
            });

            if (validtildate) {
                logger.logError(" Valid Till Date is less than the Valid From date");
            } else {
                if ($scope.quotation.comments == null) {
                    $scope.quotation.comments = '';
                }
                $scope.obj.comments=$scope.quotation.comments;
                $http.post('app/customerRateRequest/updateExtendCRR', $scope.obj).success(function(datas) {
                    if (datas.success == true) {
                        if($scope.companydetails.text!='C0001'){
                            $scope.quotation.comments ='';
                            ngDialog.openConfirm({
                                template :
                                ' <div class="modal-header">ALERT</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +datas.message+ '  <div class="modal-footer">' +
                                '    <button class="btn btn-danger" ng-click="closebulkThisDialog()">Close</button>' + '  </div>',                  
                                plain : true,
                                scope : $scope
                            })
                        }else{
                            $scope.rowCollection = [];
                            logger.logSuccess(datas.message);
                        }
                    } else {
                        if($scope.companydetails.text!='C0001'){
                            ngDialog.openConfirm({
                                template :
                                ' <div class="modal-header">ALERT</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +datas.message+ '  <div class="modal-footer">' +
                                '    <button class="btn btn-danger" ng-click="closebulkThisDialog()">Close</button>' + '  </div>',                  
                                plain : true,
                                scope : $scope
                            })
                        }else{
                            logger.logError(datas.message);
                        }
                    }
                }).error(function(data) {
                });
            }

        } else if (obj.length > 0 && $scope.type == 'updateQuote') {

            $scope.obj = {
                "lQuotationBean" : obj
            };
            $http.post('app/customerRateRequest/updatepayerQuote', $scope.obj).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess(datas.message);
                } else {
                    logger.logError(datas.message);
                }
            }).error(function(data) {

            });

        } else {
            logger.logError("Please select atleast one quotation");
        }

    
        
    }
    
    $rootScope.closebulkThisDialog = function() {
        $scope.rowCollection = [];
        ngDialog.close();
    };

});

// Copy function
app.controller('customerRateReqCustCopyCtrl', function($scope,validationService,$stateParams, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster) {


    $scope.disableSaveBut=false;
    $scope.copyQuot = function(index, row) {
        var idx = index - 1;
    
        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }
    
    $scope.slotList = [];    
    $http.get('app/Quotation/getSlot').success(function(datas) {
       
        $scope.slotList = datas.lQuotationBean;
        console.log($scope.slotList);
    }).error(function(data) {

    });
   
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
    $scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.quotation.mloCode='';
            $('#mlo_id .selectivityId').click();
        }
        else if(obj=='VESSEL'){
            $scope.quotation.vessel='';
            $('#vessel_id .selectivityId').click();
        }
        else if(obj=='QUOTTYPE'){
            $scope.quotation.quotationType='';
            $('#quotationType_id .selectivityId').click();
        }   else if(obj=='VOYAGE'){
            $scope.quotation.voyage='';
            $('#voyage_id .selectivityId').click();
        }else if (obj == 'SLOTTYPE') {
            $scope.quotation.subslot = '';
            $('#subslot_id .selectivityId').click();
        }

       
    }
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    $scope.checkValidation=function(){       
        var alertmsg="<ui><h4>Please fill the required fields</h4>";
        var msg="";
        if($scope.checkundefined($scope.quotation.mloCode)){
            msg=msg+"<li>CUSTOMER :Field is required.</li>";
        } if($scope.checkundefined($scope.quotation.quotationType)){
            msg=msg+"<li>QUOTATION TYPE :Field is required.</li>";
        }
        
        if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.vessel)){
            msg=msg+"<li>VESSEL :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.voyage)){
            msg=msg+"<li>VOYAGE :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.teus)){
            msg=msg+"<li>TEUS :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.projVolume)){
            msg=msg+"<li>Projected Volume :Field is required.</li>";
        }
        /*if($scope.checkundefined($scope.quotation.custEmailId)){
            msg=msg+"<li>EMAIL :Field is required.</li>";
        }else{
            var email=$scope.quotationForm["custEmailId"];
            var emarr=$scope.quotation.custEmailId.split(",");
            var re = /^[_a-zA-Z0-9]+(\.[_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-z]{2,4})$/;
            angular.forEach(emarr, function(e, index) {    
                if (e.trim()  == '' || $scope.checkundefined(e.trim().match(re)) || e.trim().match(re).length==0)
                {
                    msg=msg+"<li>"+e+ " - Email format wrong.Please enter a valid email address..</li>";
                    
                }
            });          
          if (!$scope.quotation.custEmailId.toUpperCase().includes($scope.userDetails.email.toUpperCase())) {
                    msg=msg+"<li> Email is not matching with your login ID.</li>";
			}
         
        }*/
    
       
        
        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {            
            chargesDetail.subValidfroms=$("#subValidfrom" + index).val();
            chargesDetail.subValidTos=$("#subValidTo" + index).val();
            if($scope.checkundefined(chargesDetail.termsofshipment)){
                msg=msg+"<li>Row :"+(index+1)+"# TERMS OF SHIPMENT :Field is required.</li>";
            }
            var company='C0003'
            if( $scope.checkundefined(chargesDetail.service)){
                msg=msg+"<li>Row :"+(index+1)+"# SERVICE :Field is required.</li>";
            }else{
                if(!$scope.checkundefined(chargesDetail.service)){
                    var checkdta = $filter('filter')($scope.sectorList, {
                        id : chargesDetail.service
                    },true);
                    if(checkdta !=undefined && checkdta.length !=0){
                        company=checkdta[0].baseCompany
                    }
                }
            }
                var polva = $filter('filter')(chargesDetail.portList, {
                    id : chargesDetail.pol
                },true);
                
                var podva = $filter('filter')(chargesDetail.portList, {
                    id : chargesDetail.pod
                },true);
           
            
            if($scope.checkundefined(chargesDetail.pol)){
                msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
            }else if($scope.checkundefined(polva) || polva.length<=0){
                msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
            }
            if($scope.checkundefined(chargesDetail.pod)){
                msg=msg+"<li>Row :"+(index+1)+"# POD :Field is required.</li>";
            }else  if($scope.checkundefined(podva) || podva.length<=0){
                msg=msg+"<li>Row :"+(index+1)+"# POD :Field is required.</li>";
            }
            if($scope.companydetails.text !='C0001' && $scope.userDetails.userId!='E640' && $scope.userDetails.userId!='E1447' && 
                    $scope.userDetails.userId!='E557' && $scope.userDetails.userId!='E461' && $scope.userDetails.userId!='E792'
                        && $scope.userDetails.userId!='E276'&&  $scope.checkundefined(chargesDetail.payer)){
                msg=msg+"<li>Row :"+(index+1)+"# PAYER :Field is required.</li>";
            }

           
            if($scope.checkundefined(chargesDetail.subValidfroms)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM :Field is required.</li>";
            }else if($scope.quotationForm["subValidfrom"+index].$invalid){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM Must be a valid date format (dd/mm/yyyy).</li>";
            }
            if($scope.checkundefined(chargesDetail.subValidTos)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL :Field is required.</li>";
            }else if($scope.quotationForm["subValidTo"+index].$invalid){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL Must be a valid date format  (dd/mm/yyyy).</li>";
            }         
            
    
            
        });
        alertmsg=alertmsg+msg+"</ui>";
        if($scope.checkundefined(msg)){
            return '';
        }else 
         {
            return  alertmsg;
        }
        
      
        
    }
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.ratecontrolList = [];   
    var url = 'app/ratecontrol/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
    $http.get(url).success(function(data) {
        if (data.success == true) {
            $scope.ratecontrolList= data.lRateControlBean;
        } else {
            logger.logError("Error Please Try Again");
        }
    
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");

        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $("#handsonprevdiv" + index).css("display", "block");

            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
            $("#handsonprevdiv" + index).css("display", "none");

        }

    }
   
    $scope.termsofshipmentList = [];
    $scope.quotationTypeList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];

    $scope.getQuotationType = function() {       

        $http.get('app/customerRateRequest/quotType').success(function(data) {

            $scope.quotationTypeList = data.commonUtilityBean;

        }).error(function(data) {

        });
    }
    $scope.containerTypeList=[];
    $scope.containerTypeBillingList=[];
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
        data["id"] = "TK/CY";
        data["text"] = "TK/CY";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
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
        
        data = {};
        data = [{id:"OOG",text:"OOG"},{id:"BREAKBULK",text:"BREAKBULK"},{id:"CASHEW",text:"CASHEW"},{id:"SPECIAL RATE",text:"SPECIAL RATE"},
                {id:"MUNTAJAT CARGO",text:"MUNTAJAT CARGO"},{id:"HELIUM TANKS",text:"HELIUM TANKS"},{id:"LPG TANKS",text:"LPG TANKS"},
                {id:"T/S",text:"T/S"},{id:"CAR",text:"CAR"},{id:"FLEXI GENERAL",text:"FLEXI GENERAl"},
                {id:"MESSAID CARGO",text:"MESSAID CARGO"},{id:"T/S HAZ",text:"T/S HAZ"},
                {id:"T/S REEFER",text:"T/S REEFER"},{id:"OOG SPECIAL",text:"OOG SPECIAL"},{id:"GWADAR",text:"GWADAR"},
                {id:"WET BLUE SHIPMENTS",text:"WET BLUE SHIPMENTS"},{id:"MIXED IMCO",text:"MIXED IMCO"},{id:"REEFER+OOG",text:"REEFER+OOG"}
                ,{id:"REEFER SPECIAL RATE",text:"REEFER SPECIAL RATE"},{id:"T/S ON CUSTOMER ACCOUNT",text:"T/S ON CUSTOMER ACCOUNT"},
                {id:"LUMPSUM",text:"LUMPSUM"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO"},
                {id:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"},
        		{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"},
        		{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"},
        		{id:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"}];
        $scope.containerTypeList=data;

        data = {};
        data = [{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"JV TBL",text:"JV TBL"}];
        $scope.containerTypeBillingList=data;
    }

	$scope.currencyList=[];
     var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
        
    $scope.currencyList.push(currList);
    
    $scope.quotation = {
        vessel : '',
        quotationType : '',
        currencyCode : 'USD',
        voyage : '',
        mloCode : '',
        mlo : '',
        custEmailId:'',
        payerList:[],
        charges : [],
        tendershare:0,
        teus:0,
        projVolume:0,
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
        
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.quotation.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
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
							if ($scope.quotation.files == undefined || $scope.quotation.files == null || $scope.quotation.files == '') {
								$scope.quotation.files = [];
							}
							$scope.quotation.files.push({
								filename: $scope.excelfile.name,
								filepath: '', quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

	}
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
    $scope.disabled=false;
    $scope.editdata = function() {
        $scope.mloMaster = [];

        $scope.getQuotationType();
        $scope.getTermsOfShipment();

        $scope.id = $stateParams.quotationNo;
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;

            $http.get('app/TransQuot/getVessel').success(function(datas) {
                $scope.vesselList = datas;
                $scope.defaultvesselList = angular.copy($scope.vesselList);

                $http.get('app/Quotation/getPayementCenter').success(function(datas) {
                    $scope.paymentcenter = datas.lQuotationBean;

                    $http.get('app/customerRateRequest/getSector').success(function(datas) {
                        $scope.sectorList = datas.commonUtilityBean;
                        
                        let url = '';
                        
                        console.log("Id = ", $scope.id);
                        if($scope.id.startsWith('RR')) {
							url = 'app/customerRateRequest/viewModifyRateforCustomer';
						} else {
							url = 'app/Quotation/saveAsQuotDetails';
						}

                        $http.post(url, $scope.id).success(function(datas) {
                            $scope.quotations = datas.lQuotationBean[0];
                            $scope.quotation = {
                                vessel : '',
                                quotationType : '',
                                voyage : '',
                                mloCode : '',
                                payerList:[],
                                custEmailId:'',
                                tendershare:0,
                                teus:0,
                                projVolume:0,
                                containerType:'',
                                modeofcrr:'',
                                charges : [ {
                                    chargesDetails : [ {
                                        termsofshipment : 'FIFO',
                                        portList : [],
                                        payerList : [],
                                        payment : '',
                                        service : '',
                                        pol : '',
                                        pod : '',
                                        payer : '',
                                        subValidfroms : '',
                                        subValidTos : '',
                                        slotloss : 0.0,
                                        reqStatus:'',
                                        phcpayer:'',
                                        ipapayer:'',
                                        thcqahmdpayer:'',
                                        thcjeapayer:'',
                                        thcuqrpayer:'',
                                        qty1:0,
                                        qty2:0,
                                        qty3:0,
                                        rate1:0,
                                        rate2:0,
                                        rate3:0,
                                        trans:false
                                    } ]
                                } ]
                            }

                            $scope.quotation.mloName = $scope.quotations.mloName;
                            $scope.quotation.dataOfIssues = $scope.quotations.dataOfIssue;
                            $scope.quotation.currencyCode = $scope.quotations.currencyCode;
                            $scope.quotation.paymentTerms = $scope.quotations.paymentTerms;
                            $scope.quotation.quotationType = $scope.quotations.quotationType;
                            $scope.quotation.mloCode = $scope.quotations.mloCode;
                            $scope.quotation.vessel = $scope.quotations.vessel;
                            $scope.quotation.payerList = $scope.quotations.payerList;
                            $scope.quotation.approveby=$scope.quotations.approveby;
                            $scope.quotation.custEmailId=$scope.quotations.custEmailId;
                            $scope.quotation.tendershare=$scope.quotations.tendershare;
                            $scope.quotation.teus=$scope.quotations.teus;  
							$scope.quotation.projVolume = $scope.quotations.projVolume;                                                    
                            $scope.quotation.subslot = $scope.quotations.subslot;
                            $scope.quotation.containerType=$scope.quotations.containerType;
                            $scope.quotation.containerTypeBilling=$scope.quotations.containerTypeBilling;
                            $scope.quotation.woNo=$scope.quotations.woNo; 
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
                           $scope.quotation.files=[];
                            $scope.quotation.charges = [ {
                                chargesDetails : []
                            } ];
                            if ($scope.quotations.vessel != null && $scope.quotations.vessel != undefined && $scope.quotations.vessel != '') {
                                $http.get('app/commonUtility/voyageList?vesselCode='+$scope.quotations.vessel).success(function(datas) {
                                    $scope.voyageList = datas;
                                    $scope.voyage = $scope.quotations.voyage;
                                    var obj = $filter('filter')($scope.voyageList, {
                                        id : $scope.quotations.voyage
                                    },true);
                                    $scope.quotation.voyage = $scope.quotations.voyage;
                                }).error(function(data) {

                                });
                            }
                            angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

                                var table = {
                                    select : '',
                                    service : chargesDetail.sectorCode,
                                    pol : chargesDetail.pol,
                                    pod : chargesDetail.pod,
                                    payer : chargesDetail.payerCode,
                                    subValidfroms : chargesDetail.validFrom,
                                    subValidTos : chargesDetail.validTill,
                                    handson : chargesDetail.handson,
                                    remarks : chargesDetail.remarks,
                                    payment : chargesDetail.payment,
                                    termsofshipment : chargesDetail.termsofshipment,                                    
                                    portList : chargesDetail.portList,
                                    payerList : chargesDetail.payerList,
                                    slotloss : chargesDetail.slotloss,
                                    disabled:false,
                                    reqStatus:'WAITING',
                                    phcpayer:chargesDetail.phcpayer,
                                    thcqahmdpayer:chargesDetail.thcqahmdpayer,
                                    thcjeapayer:chargesDetail.thcjeapayer,
                                    thcuqrpayer:chargesDetail.thcuqrpayer,
                                    ipapayer:chargesDetail.ipapayer,
                                    qty1:chargesDetail.qty1,
                                    qty2:chargesDetail.qty2,
                                    qty3:chargesDetail.qty3,
                                    rate1:chargesDetail.rate1,
                                    rate2:chargesDetail.rate2,
                                    rate3:chargesDetail.rate3,
                                    trans:chargesDetail.trans,
                                    pricingremarks:chargesDetail.pricingremarks,
                                    
                                }
                                
                              
                                
                                var size = [];
                                $scope.quotation.charges[0].chargesDetails.push(table);

                            });
                            $http.get('app/Quotation/handsonData').success(function(datas) {
                                if (datas.success == true) {
                                    var data = datas.ldata;
                                    $scope.surcharge = data[0].surchargeDefault;
                                    $scope.surchargesData = data[0].surchargeDefault;
                                    $scope.defaultdata = angular.copy($scope.surchargesData);
                                    $scope.container = data[0].container;
                                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                                    angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

                                        $scope.quotation.charges[0].chargesDetails[index].payer = $scope.quotations.charges[0].chargesDetails[index].payerCode;
                                        $scope.quotation.voyage = $scope.quotations.voyage;
   
                                        hideActivePapers(index, 'handson', chargesDetail.handson, $scope.container,chargesDetail.approveby);
                                        $('#subValidToDate' + index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                            minDate: "01/01/2015"
                                        })
                                        $("#subValidToDate" + index).on("dp.change", function(e) {
                                            var from = $("#subValidfrom" + index).val();
                                            var date = from.split("/");
                                            from = new Date(date[2], date[1] - 1, date[0]);
                                            var to = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid To greater then  Valid From");
                                                $("#subValidTo" + index).val('');
                                            }
                                        
                                            $scope.quotation.charges[0].chargesDetails[index].subValidTos=$("#subValidTo" + index).val();
                                        });
                                        $('#subValidfromDate' + index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                            minDate: "01/01/2015"
                                        })
                                        $("#subValidfromDate" + index).on("dp.change", function(e) {
                                            var to = $("#subValidTo" + index).val();
                                            var date = to.split("/");
                                            to = new Date(date[2], date[1] - 1, date[0]);

                                            var from = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid From less then  Valid To");
                                                $("#subValidfrom" + index).val('');

                                            }
                                            $scope.quotation.charges[0].chargesDetails[index].subValidfroms=$("#subValidfrom" + index).val();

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
        }).error(function(data) {

        });
        }).error(function(data) {

        });

    }
    $scope.mloList = [];
    $scope.isccat =false;
    $scope.$watch('quotation.mloCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if ($scope.mloList.length > 0) {
                var obj = $filter('filter')($scope.mloList, {
                    id : newValue
                },true);
                $scope.quotation.paymentTerms = obj[0].paymentTerms;
            }
            $scope.payerPorts = {
                    mloCode : newValue,
                    pol : '',
                    pod : ''
                }
      
            
                $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {

                    $scope.quotation.payerList = payerPortsdata.lQuotationBean;

                }).error(function(data) {

                });
            $http.post('app/customerRateRequest/getPhcPort', newValue).success(function(payerPortsdata) {

                $scope.payerList = payerPortsdata.lQuotationBean;

            }).error(function(data) {

            });
             angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                $scope.payerPorts = {
                    mloCode : newValue,
                    pol : row.pol,
                    pod : row.pod,
                    quotationNo:$stateParams.quotationNo
                }
                handpervQuot(index,$scope.payerPorts)

           });
             
             $http.post('app/customerRateRequest/getCustCategory', newValue).success(function(data) {
                 
                 if(data)
                     {
                     $scope.isccat =true;
                     console.log($scope.isccat);
                     }
                 else
                     {
                     $scope.isccat =false;
                     console.log($scope.isccat);
                     }
                 
                 
             }).error(function(data) {

             });

        } else {
            if ($scope.quotation.charges.length == 1) {
                angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                    $scope.quotation.charges[0].chargesDetails[index].payerList = [];
                    $scope.quotation.charges[0].chargesDetails[index].payer = '';
                });
            }

        }

    });
    function handpervQuot(index, payerPorts) {
        $http.post('app/qTariff/getPerviousQuotation', payerPorts).success(function(payerPortsdata) {

            var $container = $("#handsonPrev" + index);
            var type = "";
            if (payerPortsdata.ldata.length > 0) {
                type = payerPortsdata.ldata[0].QUOT
            }
            $container.handsontable({
                data : payerPortsdata.ldata,
                colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
                columns : [ {

                    "data" : "Type",
                    readOnly : true
                }, {
                    "data" : "M20",
                    readOnly : true
                }, {
                    "data" : "M40",
                    readOnly : true
                }, {
                    "data" : "M45",
                    readOnly : true
                }, {
                    "data" : "D20",
                    readOnly : true
                }, {
                    "data" : "D40",
                    readOnly : true
                }, {
                    "data" : "D45",
                    readOnly : true
                } ],
            });

        }).error(function(data) {

        });
    }
    $scope.payerList =[];
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var todayDate = dd + '/' + mm + '/' + yyyy;
    $scope.dropdownValue = function() {
        $scope.edit = false;

        $scope.quotation = {
            vessel : '',
            quotationType : '',
            voyage : '',
            mloCode : '',
            payerList:[],
           custEmailId:'',
           tendershare:0,
           teus:0,
           projVolume:0,
           containerType:'',
           modeofcrr:'',
            charges : [ {
                chargesDetails : [ {
                    termsofshipment : 'FIFO',
                    portList : [],
                    payerList : [],
                    payment : '',
                    service : '',
                    pol : '',
                    pod : '',
                    payer : '',
                    subValidfroms : todayDate,
                    subValidTos : todayDate,
                    slotloss : 0.0,
                    reqStatus:'WAITING',
                    phcpayer:''  ,
                    thcqahmdpayer:'',
                    thcjeapayer:'',
                    thcuqrpayer:'',
                    ipapayer:'',
                    qty1:0,
                    qty2:0,
                    qty3:0,
                    rate1:0,
                    rate2:0,
                    rate3:0,
                    trans:false
                } ]
            } ]
        }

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

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/customerRateRequest/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
       
            
        }).error(function(data) {

        });
        $http.get('app/Quotation/getPayementCenter').success(function(datas) {
            $scope.paymentcenter = datas.lQuotationBean;
        }).error(function(data) {

        });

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

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[0].portList = datas.lQuotationBean;

                }).error(function(data) {

                });
                $http.get('app/customerRateRequest/polport').success(function(datas) {
                    
                    $scope.quotation.charges[0].chargesDetails[0].polportList = datas.commonUtilityBean; 

                }).error(function(data) {

                });

                hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container,'');
                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('')
                    }
                    
                    $scope.quotation.charges[0].chargesDetails[0].subValidTos=$("#subValidTo0").val();

                });
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('')
                    }
                    $scope.quotation.charges[0].chargesDetails[0].subValidfroms=$("#subValidfrom0").val();
                   
                });

            }
        }).error(function(data) {

        });

    }
  

     $scope.functiondata = function() {
        $scope.id = $stateParams.quotationNo;        
            $scope.editdata();
            $scope.edit = false;
         
    }
    $scope.functiondata();
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var todayDate = dd + '/' + mm + '/' + yyyy;
    $scope.addRow = function(tables) {

        var chargedata = {
            termsofshipment : 'FIFO',
            portList : [],
            payerList : [],
            payment : '',
            service : '',
            pol : '',
            pod : '',
            payer : '',
            subValidfroms : todayDate,
            subValidTos : todayDate,
            slotloss : 0.0,
            reqStatus:'WAITING',
            qty1:0,
            qty2:0,
            qty3:0,
            rate1:0,
            rate2:0,
            rate3:0,
            trans:false
        }
        tables.chargesDetails.push(chargedata);
        var len = tables.chargesDetails.length;
        var ln = len - 1;
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[ln].portList = datas.lQuotationBean;
                }).error(function(data) {

                });
                
    $http.get('app/customerRateRequest/polport').success(function(datas) {
                    
                    $scope.quotation.charges[0].chargesDetails[ln].polportList = datas.commonUtilityBean; 

                }).error(function(data) {

                });

                hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container,'');
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidToDate" + ln).on("dp.change", function(e) {
                    var from = $("#subValidfrom" + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo" + ln).val('')
                    }
                    $scope.quotation.charges[0].chargesDetails[ln].subValidTos=$("#subValidTo" + ln).val();
                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidfromDate" + ln).on("dp.change", function(e) {
                    var to = $("#subValidTo" + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom" + ln).val('')
                    }
                    
                    $scope.quotation.charges[0].chargesDetails[ln].subValidfroms=$("#subValidfrom" + ln).val();
                    
                  
                    

                });
            }
        }).error(function(data) {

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

    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+ newValue).success(function(datas) {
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
    

    $scope.submit = function(transQuotForm) {

  var alertmsg=$scope.checkValidation();
        
        if($scope.checkundefined(alertmsg)){
            $scope.save(transQuotForm);            
        }else{
            logger.logError(alertmsg);
        }
       /* if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.save(transQuotForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }*/
    };
    $scope.cancel = function() {
        $location.path("/customerRateRequest/list");

    };
    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
    }).error(function(datas) {
 });
    $scope.save = function() {
        var quotation = $scope.quotation;
        var s1 = "";
        var dohvalid=false,uqrvalid=false,bbovalid=false,mesvalid=false,sudvalid=false;
        $scope.validated = true;
        var invalid = false;
        var msg = "";
	     $scope.quotation.modeofcrr='SA';        
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.pod ==row.pod && subrow.payer ==row.payer && subrow.service ==row.service ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        invalid=true;
                    }
                }
            });
            
        });
        if(invalid){
            logger.logError(msg);
            return false;
        }
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            row.updatedhistory='';
            
            if($scope.checkundefined(row.handson.length) || row.handson.length == 0 || row.handson[0].Type ==''||row.handson[0].Type ==null) {
				dohvalid = true;
				msg = "Please add charges or add NIL charges";
			}
            
            angular.forEach(gtJSON, function(handson, handId) {
                if(handson.Type=='OF' && (handson.M20==undefined || handson.M20==null || handson.M20==0)
                        && (handson.M40==undefined || handson.M40==null || handson.M40==0)
                        && (handson.M45==undefined || handson.M45==null || handson.M45==0)
                        && (handson.D20==undefined || handson.D20==null || handson.D20==0)
                        && (handson.D40==undefined || handson.D40==null || handson.D40==0)
                        && (handson.D45==undefined || handson.D45==null || handson.D45==0)){
                    dohvalid=true;
                   // msg="Please add OF charges";
                    
                    
                    
                    
                    if(($scope.quotation.containerType=='BREAKBULK' || $scope.quotation.containerType=='LUMPSUM') && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')){
                        dohvalid = true;
                        msg = "Please add OF charges";
                    }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')) {
                        dohvalid = true;
                        msg = "Please add OF charges";
                    }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                        dohvalid = true;
                        msg = " NIL value not allow for OF charge";
                    }
                }else if(handson.Type == 'OF' &&  $scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                    dohvalid = true;
                    msg = " NIL value not allow for OF charge";
                }
       
                    
                    
                
                
            })
          
            if (row.pol == 'QADOH' || row.pod == 'QADOH'){
                dohvalid=true;
                msg="Please add THC charges"
            }
            if (row.pol == 'SOBBO' || row.pod == 'SOBBO'){
                bbovalid=true;
                msg="Please add THC charges"
            }
            if(row.pol == 'UQR' || row.pod == 'UQR' ){
                uqrvalid = true; 
                msg="Please add THC charges"
            }
            
            if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
           
            if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                dohvalid = true;
                msg = "Please add THC charges"
            }   
           
            if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                mesvalid = true;
                msg = "Please add THC charges"
            }   
           
            if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                sudvalid = true;
                msg = "Please add THC charges"
            }   
            
            if (row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO' || row.pol == 'CNSHA' || row.pod == 'CNSHA' || row.pol == 'CNNGB' || row.pod == 'CNNGB' || row.pol == 'QAMES' || row.pod == 'QAMES' || row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                
                
                if(row.pol == 'QADOH' || row.pod == 'QADOH' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT DOHA' ){                            
                            dohvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT DOHA' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            dohvalid = true;                       
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SOBBO' || row.pod == 'SOBBO' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='BERBERRA THC' ){ 
                            bbovalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='BERBERRA THC' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            bbovalid = true;                       
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT UMMQASR' ){                           
                            uqrvalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT UMMQASR' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            uqrvalid = true;                       
                            msg = "Please add charges for  THC AT UMMQASR Surcharge";
                        }
                        
                    });
                }
                
                
                



                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                                   debugger;
                                   angular.forEach(gtJSON, function(json, jsindex) {
                                       if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI') {
                                           dohvalid = false;

                                       }

                                       if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                           dohvalid = true;
                                           msg = "Please add charges for THC AT SHANGHAI Surcharge";
                                       }

                                   });
                               }

                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                                   debugger;
                                   angular.forEach(gtJSON, function(json, jsindex) {
                                       if (json.Type != null && json.Type.trim() == 'THC AT NINGBO') {
                                           dohvalid = false;

                                       }

                                       if (json.Type != null && json.Type.trim() == 'THC AT NINGBO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                           dohvalid = true;
                                           msg = "Please add charges for THC AT NINGBO Surcharge";
                                       }

                                   });
                               }  
                if(row.pol == 'QAMES' || row.pod == 'QAMES' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT MESAIEED' ){                            
                            mesvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT MESAIEED' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            mesvalid = true;                       
                            msg = "Please add charges for  THC AT MESAIEED Surcharge";
                        }
                        
                    });
                }
                if(row.pol == 'SDPZU' || row.pod == 'SDPZU' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT PORT SUDAN' ){                            
                            sudvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT PORT SUDAN' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            sudvalid = true;                       
                            msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                        }
                        
                    });
                }
            }
        });
        var rvalid=false;
        var html="";
 angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
     
     var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
     var gtJSON = JSON.parse(gtdata);
     $scope.obj={
             mlo:$scope.quotation.mloCode,
             pol:row.pol,
             pod:row.pod
     }
     row.autoapprove='N'
     row.status="WAITING";
             angular.forEach(gtJSON, function(json, maidx) {
                 
                 if(json.Type!=null && json.Type=='OF'){
                     
                     var mloCategory = $filter('filter')($scope.mloList, {
                         id : $scope.quotation.mloCode
                     });
                     var company='C0001';
                     if(row.service  !='' && row.service!=undefined && row.service !=null  ){
                         var checkdta = $filter('filter')($scope.sectorList, {
                             id : row.service
                         },true);
                         if(checkdta !=undefined && checkdta.length !=0){
                             company=checkdta[0].baseCompany
                         }
                     }
                    
                     
                     
                     var dats =  [];
                     
                     if(company=='C0003' && $scope.userDetails.userId!='E640' && $scope.userDetails.userId!='E1447' && 
                             $scope.userDetails.userId!='E557' && $scope.userDetails.userId!='E461' && $scope.userDetails.userId!='E792'
                                 && $scope.userDetails.userId!='E276'){
                         dats = $filter('filter')($scope.ratecontrolList, {
                            pol:row.pol,pod:row.pod
                         });
                     }
                     if(dats !=undefined && dats.length !=0){
                         var date = row.subValidfroms.split("/");
                         var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                         date = row.subValidTos.split("/");
                         var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                         
                         var date = dats[0].fromdate.split("/");
                         var fromdate = new Date(date[2], date[1] - 1, date[0]);
                         date =dats[0].todate.split("/");
                         var todate = new Date(date[2], date[1] - 1, date[0]);
                         
                         
                         
                         
                     }
                     if(dats ==undefined || dats.length ==0){                        
                         row.status="WAITING";
                         row.autoapprove='N'
                     }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                         row.status="WAITING";
                         row.autoapprove='N'
                     }else{
                         
                         if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                 && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                 (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                 &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                                && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                        &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                          )  {
                             row.status="ACCEPTED"
                                 row.autoapprove='Y'
                         }else{
                           //  rvalid=true;
                         }
                         if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                                 dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                                 
                         || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                         dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                             var maxvalue=0;
                             var minvalue=0;
                             var raterequ=0;
                             if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                                 maxvalue=dats[0].m20ceil;
                                 minvalue=dats[0].m20floor;
                                 raterequ=json.M20;
                             }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                                 maxvalue=dats[0].m40ceil;
                                 minvalue=dats[0].m40floor;
                                 raterequ=json.M40;
                             }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                                 maxvalue=dats[0].m45ceil;
                                 minvalue=dats[0].m45floor;
                                 raterequ=json.M45;
                             }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                                 maxvalue=dats[0].d20ceil;
                                 minvalue=dats[0].d20floor;
                                 raterequ=json.D20;
                             }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                                 maxvalue=dats[0].d40ceil;
                                 minvalue=dats[0].d40floor;
                                 raterequ=json.D40;
                             }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                                 maxvalue=dats[0].d45ceil;
                                 minvalue=dats[0].d45floor;
                                 raterequ=json.D40;
                             }
                             
                             
                             
                            html=html+"<tr>"+
                             "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                             "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                             "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                             "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                             "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                             "<tr><td  > <b>POD </b>" +row.pod+ "</td></tr>";                          
                              
                             
                           //  rvalid = true;
                             msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                         }
                         }

                 }
             
         });
   
     
 });
 if(rvalid){
     ngDialog.openConfirm({            
         template:
             
' <div class="modal-header">CONFIRMATION</div> '+
             '  <div class="row"> '+
             '  <div class="col-lg-12"> '+
             '   <div class="col-lg-12"> '+
             '  OF Rate less than rate control rate.Do you want to Continue? '+
             '    </div> '+
             '   </div>  '+
             '  </div> '+
             '  <div class="modal-footer">'+

             '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
             '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
             '  </div>'
              ,
         plain: true,
         scope:$scope           
     }).then(function(value){
         rvalid = false;          


         var frmData = new FormData();
         frmData.append("file", $scope.excelfile);

         //  $scope.quotation.file= frmData ;

         $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
         console.log(quotation);

      
    	$scope.disableSaveBut=true;
         $http.post('app/customerRateRequest/savCustomerRateRequest', $scope.quotation).success(function(data) {
             if (data.success == true) {
                
                  if ($scope.files.length > 0) {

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
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }else{
                     logger.logSuccess("Data Saved Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }
                
    			$scope.disableSaveBut=false;
             } else {
    			$scope.disableSaveBut=false;
                 logger.logError(data.message);
             }

         }).error(function(data) {
    			$scope.disableSaveBut=false;
             logger.logError("Error Please Try Again");
         });
     
     },function(reject){
         console.log(reject);
         
         
     });
 
 }else{
     if (dohvalid || uqrvalid || bbovalid  || rvalid || mesvalid || sudvalid)  {
         logger.logError(msg)

     } else {

         var frmData = new FormData();
         frmData.append("file", $scope.excelfile);

         //  $scope.quotation.file= frmData ;

         $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
         console.log(quotation);

       

    	$scope.disableSaveBut=true;
         $http.post('app/customerRateRequest/savCustomerRateRequest', $scope.quotation).success(function(data) {
             if (data.success == true) {
                 if ($scope.files.length > 0) {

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
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }else{
                     logger.logSuccess("Data Saved Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }
    			$scope.disableSaveBut=false;
             } else {
    			$scope.disableSaveBut=false;
                 logger.logError(data.message);
             }

         }).error(function(data) {
    			$scope.disableSaveBut=false;
             logger.logError("Error Please Try Again");
         });
     }
 }

    }

    
    function hideActivePapers(index, handsontable, data, container,approved) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL" ],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50,100 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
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
                        //if($scope.companydetails.text !='C0003' && $scope.companydetails.text !='C0017'){
                          //  $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');
                        //}
                       

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                       // if($scope.companydetails.text !='C0003' && $scope.companydetails.text !='C0017'){
                        //$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');
                        //}

                    }

                }

            } ,cells : function(r, c, prop) {
                var cellProperties = {};
               
                if(approved!='' && approved !=null && approved!=undefined && approved!='null'){
                    cellProperties.readOnly = true;
                }
                return cellProperties;
            }

        });

    }
    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }

});
// 7.8.15
app.controller('customerRateReqCustAddCtrl', function($scope,validationService,$stateParams, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster,sharedDataService,sfsRateService) {

    $scope.copyQuot = function(index, row) {
        var idx = index - 1;

        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }

    /*
     * SFS RATE FLOOR CHECK (F3895)
     *
     * The row controller (customerratereqtableCtrl) caches the customer's filed
     * SFS rates per row in sharedDataService as soon as POL/POD/validity are
     * chosen. Here we compare what the user actually typed against that floor
     * and refuse the save when it falls short -- the same hard block the MRG
     * comparison applies.
     *
     * Returns an array of messages; empty means the row clears the floor.
     */
    $scope.checkSfsFloor = function(rowIndex, enteredRows) {
        return sfsRateService.compare(sharedDataService.getSfsRateData(rowIndex), enteredRows,
                "Row " + (rowIndex + 1) + ": ");
    };

    $scope.slotList = [];
    $http.get('app/Quotation/getSlot').success(function(datas) {
       
        $scope.slotList = datas.lQuotationBean;
        console.log($scope.slotList);
    }).error(function(data) {

    });
    
   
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
    $scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.quotation.mloCode='';
            $('#mlo_id .selectivityId').click();
        }
        else if(obj=='VESSEL'){
            $scope.quotation.vessel='';
            $('#vessel_id .selectivityId').click();
        }
        else if(obj=='QUOTTYPE'){
            $scope.quotation.quotationType='';
            $('#quotationType_id .selectivityId').click();
        }   else if(obj=='VOYAGE'){
            $scope.quotation.voyage='';
            $('#voyage_id .selectivityId').click();
        }else if (obj == 'SLOTTYPE') {
            $scope.quotation.subslot = '';
            $('#subslot_id .selectivityId').click();
        }

       
    }
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    $scope.checkValidation=function()
    {      
        var alertmsg="<ui><h4>Please fill the required fields</h4>";
        var msg="";
        if($scope.checkundefined($scope.quotation.mloCode)){
            msg=msg+"<li>CUSTOMER :Field is required.</li>";
        } if($scope.checkundefined($scope.quotation.quotationType)){
            msg=msg+"<li>QUOTATION TYPE :Field is required.</li>";
        }
       
        if ($scope.checkundefined($scope.quotation.currencyCode)) {
            msg = msg + "<li>CURRENCY :Field is required.</li>";
        }
      
        if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.vessel)){
            msg=msg+"<li>VESSEL :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.voyage)){
            msg=msg+"<li>VOYAGE :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.teus)){
            msg=msg+"<li>TEUS :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.projVolume)){
            msg=msg+"<li>Projected Volume :Field is required.</li>";
        }
        /*if($scope.checkundefined($scope.quotation.custEmailId)){
            msg=msg+"<li>EMAIL :Field is required.</li>";
        }else{
            var email=$scope.quotationForm["custEmailId"];
            var emarr=$scope.quotation.custEmailId.split(",");
            var re = /^[_a-zA-Z0-9]+(\.[_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-z]{2,4})$/;
            angular.forEach(emarr, function(e, index) {    
                if (e.trim()  == '' || $scope.checkundefined(e.trim().match(re)) || e.trim().match(re).length==0)
                {
                    msg=msg+"<li>"+e+ " - Email format wrong.Please enter a valid email address..</li>";
                    
                }
            });
          if (!$scope.edit && !$scope.quotation.custEmailId.toUpperCase().includes($scope.userDetails.email.toUpperCase())) {
                    msg=msg+"<li> Email is not matching with your login ID.</li>";
			}
         
        }*/
    
       
       
        
        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {            
            chargesDetail.subValidfroms=$("#subValidfrom" + index).val();
            chargesDetail.subValidTos=$("#subValidTo" + index).val();
            if($scope.checkundefined(chargesDetail.termsofshipment)){
                msg=msg+"<li>Row :"+(index+1)+"# TERMS OF SHIPMENT :Field is required.</li>";
            }
            var company='C0003'
            if( $scope.checkundefined(chargesDetail.service)){
                msg=msg+"<li>Row :"+(index+1)+"# SERVICE :Field is required.</li>";
            }else{
                if(!$scope.checkundefined(chargesDetail.service)){
                    var checkdta = $filter('filter')($scope.sectorList, {
                        id : chargesDetail.service
                    },true);
                    if(checkdta !=undefined && checkdta.length !=0){
                        company=checkdta[0].baseCompany
                    }
                }
            }
                var polva = $filter('filter')(chargesDetail.portList, {
                    id : chargesDetail.pol
                },true);
                
                var podva = $filter('filter')(chargesDetail.portList, {
                    id : chargesDetail.pod
                },true);
           
            
            if($scope.checkundefined(chargesDetail.pol)){
                msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
            }
            if($scope.checkundefined(chargesDetail.pod)){
                msg=msg+"<li>Row :"+(index+1)+"# POD :Field is required.</li>";
            }
            if($scope.companydetails.text !='C0001' && $scope.userDetails.userId!='E640' && $scope.userDetails.userId!='E1447' && 
                    $scope.userDetails.userId!='E557' && $scope.userDetails.userId!='E461' && $scope.userDetails.userId!='E792'
                        && $scope.userDetails.userId!='E276'&&  $scope.checkundefined(chargesDetail.payer)){
                msg=msg+"<li>Row :"+(index+1)+"# PAYER :Field is required.</li>";
            }

//            if (chargesDetail.termsofshipment =='FIFO' && chargesDetail.pol=='PSA' && $scope.companydetails.text != 'C0001' 
//                && $scope.checkundefined(chargesDetail.phcpayer)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# PHC PAYER :Field is required.</li>";
//            }
            
            
            
            if($scope.checkundefined(chargesDetail.subValidfroms)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM :Field is required.</li>";
            }else if($scope.quotationForm["subValidfrom"+index].$invalid){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM Must be a valid date format (dd/mm/yyyy).</li>";
            }
            if($scope.checkundefined(chargesDetail.subValidTos)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL :Field is required.</li>";
            }else if($scope.quotationForm["subValidTo"+index].$invalid){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL Must be a valid date format  (dd/mm/yyyy).</li>";
            }         
            
    
            
        });
        alertmsg=alertmsg+msg+"</ui>";
        if($scope.checkundefined(msg)){
            return '';
        }else 
         {
            return  alertmsg;
        }
        
      
        
    }
    
    var quotation = $stateParams.quotationNo;
    
    $scope.lQuotationobj = [];
    $http.post('app/customerRateRequest/getQuotationDetails', quotation).success(function(data) {
        console.log(data);
        $scope.lQuotationobj = data.lQuotationBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $scope.custResponse = function(status) {
        $('#acceptbutton').attr('disabled', true);
        $('#rejectbutton').attr('disabled', true);
        $('#rowreject').attr('disabled', true);
        $('#rowaccept').attr('disabled', true);    
        

        var quotation = $scope.lQuotationobj[0];
        quotation.reqStatus = status;
        
        if (status == 'A') {
            if($scope.files.length>0){/*
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotationNo);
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
                
                    */}
        }
        if($scope.companyCode=='C0001'){
if($scope.files.length>0){
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotationNo);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $http.post('app/customerRateRequest/updateRemarks', $scope.lQuotationobj).success(function(data) {
                            $http.post('app/customerRateRequest/updateCustomerResponse', quotation).success(function(data) {
                                if(data.success==true){
                                if (status == 'A') {
                                    logger.logSuccess("Acceptance mail has been sent Successfully");
                                   
                                } else {
                                    logger.logSuccess("Rejection mail has been sent Successfully");
                                }
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                                $location.path("/customerRateRequest/list");
                                }else{
                                    logger.logError(data.message);
                                    $('#acceptbutton').attr('disabled', false);
                                    $('#rejectbutton').attr('disabled', false);
                                    $('#rowreject').attr('disabled', false);
                                    $('#rowaccept').attr('disabled', false);    
                                    
                                }
                                // quotation.quotationNo);
                                // console.log(data)

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            });
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
                    }
                });
                });
                
                    }else{
                        $http.post('app/customerRateRequest/updateRemarks', $scope.lQuotationobj).success(function(data) {
                            $http.post('app/customerRateRequest/updateCustomerResponse', quotation).success(function(data) {
                                if(data.success==true){
                                if (status == 'A') {
                                    logger.logSuccess("Acceptance mail has been sent Successfully");
                                   
                                } else {
                                    logger.logSuccess("Rejection mail has been sent Successfully");
                                }
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                                $location.path("/customerRateRequest/list");
                                }else{
                                    logger.logError(data.message);
                                    $('#acceptbutton').attr('disabled', false);
                                    $('#rejectbutton').attr('disabled', false);
                                    $('#rowreject').attr('disabled', false);
                                    $('#rowaccept').attr('disabled', false);    
                                    
                                }
                                // quotation.quotationNo);
                                // console.log(data)

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            });
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            });
                    }
            
        }else{
if($scope.files.length>0){
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotationNo);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $http.post('app/customerRateRequest/updateCustomerResponse', quotation).success(function(data) {
                            if(data.success==true){
                            if (status == 'A') {
                                logger.logSuccess("Acceptance mail has been sent Successfully");
                               
                            } else {
                                logger.logSuccess("Rejection mail has been sent Successfully");
                            }
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                            $location.path("/customerRateRequest/list");
                            }else{
                                logger.logError(data.message);
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            }
                            // quotation.quotationNo);
                            // console.log(data)

                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                        });
                    }
                });
                });
}
else{
    $http.post('app/customerRateRequest/updateCustomerResponse', quotation).success(function(data) {
        if(data.success==true){
        if (status == 'A') {
            logger.logSuccess("Acceptance mail has been sent Successfully");
           
        } else {
            logger.logSuccess("Rejection mail has been sent Successfully");
        }
        $('#acceptbutton').attr('disabled', false);
        $('#rejectbutton').attr('disabled', false);
        $('#rowreject').attr('disabled', false);
        $('#rowaccept').attr('disabled', false);    
        
        $location.path("/customerRateRequest/list");
        }else{
            logger.logError(data.message);
            $('#acceptbutton').attr('disabled', false);
            $('#rejectbutton').attr('disabled', false);
            $('#rowreject').attr('disabled', false);
            $('#rowaccept').attr('disabled', false);    
            
        }
        // quotation.quotationNo);
        // console.log(data)

    }).error(function(data) {
        logger.logError("Error Please Try Again");
        $('#acceptbutton').attr('disabled', false);
        $('#rejectbutton').attr('disabled', false);
        $('#rowreject').attr('disabled', false);
        $('#rowaccept').attr('disabled', false);    
        
    });
}
        }
       
    };  
    
    $scope.checkValidation1=function()
    {      
    	var fileInput = document.getElementById("fileUpload");
        var alertmsg="<ui><h4>Please fill the required fields</h4>";
        var msg="";
        if($scope.checkundefined($scope.quotation.mloCode)){
            msg=msg+"<li>CUSTOMER :Field is required.</li>";
        } 
        
        if($scope.checkundefined($scope.quotation.payerList)){
            msg=msg+"<li>PAYER :Field is required.</li>";
        } 
        if($scope.checkundefined($scope.quotation.quotationType)){
            msg=msg+"<li>QUOTATION TYPE :Field is required.</li>";
        }
        if (!fileInput || !fileInput.files || fileInput.files.length === 0) {
            msg += "<li>FILE UPLOAD : Field is required.</li>";
        }
        if($scope.checkundefined($scope.quotation.customerapprovedate)){
        	msg=msg+"<li>CUSTOMER APPROVE DATE :Field is required.</li>"; 
        	}
        if ($scope.checkundefined($scope.quotation.currencyCode)) {
            msg = msg + "<li>CURRENCY :Field is required.</li>";
        }
      
        if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.vessel)){
            msg=msg+"<li>VESSEL :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.voyage)){
            msg=msg+"<li>VOYAGE :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.teus)){
            msg=msg+"<li>TEUS :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.projVolume)){
            msg=msg+"<li>Projected Volume :Field is required.</li>";
        }
        /*if($scope.checkundefined($scope.quotation.custEmailId)){
            msg=msg+"<li>EMAIL :Field is required.</li>";
        }else{
            var email=$scope.quotationForm["custEmailId"];
            var emarr=$scope.quotation.custEmailId.split(",");
            var re = /^[_a-zA-Z0-9]+(\.[_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-z]{2,4})$/;
            angular.forEach(emarr, function(e, index) {    
                if (e.trim()  == '' || $scope.checkundefined(e.trim().match(re)) || e.trim().match(re).length==0)
                {
                    msg=msg+"<li>"+e+ " - Email format wrong.Please enter a valid email address..</li>";
                    
                }
            });
          if (!$scope.edit && !$scope.quotation.custEmailId.toUpperCase().includes($scope.userDetails.email.toUpperCase())) {
                    msg=msg+"<li> Email is not matching with your login ID.</li>";
			}
         
        }*/
    
       
       
        
        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {            
            chargesDetail.subValidfroms=$("#subValidfrom" + index).val();
            chargesDetail.subValidTos=$("#subValidTo" + index).val();
            if($scope.checkundefined(chargesDetail.termsofshipment)){
                msg=msg+"<li>Row :"+(index+1)+"# TERMS OF SHIPMENT :Field is required.</li>";
            }
            var company='C0003'
            if( $scope.checkundefined(chargesDetail.service)){
                msg=msg+"<li>Row :"+(index+1)+"# SERVICE :Field is required.</li>";
            }else{
                if(!$scope.checkundefined(chargesDetail.service)){
                    var checkdta = $filter('filter')($scope.sectorList, {
                        id : chargesDetail.service
                    },true);
                    if(checkdta !=undefined && checkdta.length !=0){
                        company=checkdta[0].baseCompany
                    }
                }
            }
                var polva = $filter('filter')(chargesDetail.portList, {
                    id : chargesDetail.pol
                },true);
                
                var podva = $filter('filter')(chargesDetail.portList, {
                    id : chargesDetail.pod
                },true);
           
            
            if($scope.checkundefined(chargesDetail.pol)){
                msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
            }else if($scope.checkundefined(polva) || polva.length<=0){
                msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
            }
            if($scope.checkundefined(chargesDetail.pod)){
                msg=msg+"<li>Row :"+(index+1)+"# POD :Field is required.</li>";
            }else  if($scope.checkundefined(podva) || podva.length<=0){
                msg=msg+"<li>Row :"+(index+1)+"# POD :Field is required.</li>";
            }
            if($scope.companydetails.text !='C0001' && $scope.userDetails.userId!='E640' && $scope.userDetails.userId!='E1447' && 
                    $scope.userDetails.userId!='E557' && $scope.userDetails.userId!='E461' && $scope.userDetails.userId!='E792'
                        && $scope.userDetails.userId!='E276'&&  $scope.checkundefined(chargesDetail.payer)){
                msg=msg+"<li>Row :"+(index+1)+"# PAYER :Field is required.</li>";
            }

//            if (chargesDetail.termsofshipment =='FIFO' && chargesDetail.pol=='PSA' && $scope.companydetails.text != 'C0001' 
//                && $scope.checkundefined(chargesDetail.phcpayer)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# PHC PAYER :Field is required.</li>";
//            }
            
            
            
            if($scope.checkundefined(chargesDetail.subValidfroms)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM :Field is required.</li>";
            }else if($scope.quotationForm["subValidfrom"+index].$invalid){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM Must be a valid date format (dd/mm/yyyy).</li>";
            }
            if($scope.checkundefined(chargesDetail.subValidTos)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL :Field is required.</li>";
            }else if($scope.quotationForm["subValidTo"+index].$invalid){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL Must be a valid date format  (dd/mm/yyyy).</li>";
            }         
            
    
            
        });
        alertmsg=alertmsg+msg+"</ui>";
        if($scope.checkundefined(msg)){
            return '';
        }else 
         {
            return  alertmsg;
        }
        
      
        
    }
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.ratecontrolList = [];   
    var url = 'app/ratecontrol/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
    $http.get(url).success(function(data) {
        if (data.success == true) {
            $scope.ratecontrolList= data.lRateControlBean;
        } else {
            logger.logError("Error Please Try Again");
        }
    
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
//    $scope.AddPayer = function(index, row) {
//    	ngDialog.open({
//            template : 'ADD_PAYER',
//            scope : $scope,
//
//        });
//    	
//    }
    
   
    $scope.reloadPopup = function () {
    	   $timeout(function() {
               location.reload(); // REFRESH THE PAGE
           }, 300);
    };
    


    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");

        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $("#handsonprevdiv" + index).css("display", "block");

            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
            $("#handsonprevdiv" + index).css("display", "none");

        }

    }
   
    $scope.termsofshipmentList = [];
    $scope.quotationTypeList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];

    $scope.getQuotationType = function() {       

        $http.get('app/customerRateRequest/quotType').success(function(data) {

            $scope.quotationTypeList = data.commonUtilityBean;

        }).error(function(data) {

        });
    }
    $scope.containerTypeList=[];
    $scope.containerTypeBillingList=[];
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
        data["id"] = "TK/CY";
        data["text"] = "TK/CY";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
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
        
        data = {};
        data = [{id:"OOG",text:"OOG"},{id:"BREAKBULK",text:"BREAKBULK"},{id:"CASHEW",text:"CASHEW"},{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"MUNTAJAT CARGO",text:"MUNTAJAT CARGO"},{id:"HELIUM TANKS",text:"HELIUM TANKS"},{id:"LPG TANKS",text:"LPG TANKS"},{id:"T/S",text:"T/S"},{id:"CAR",text:"CAR"},{id:"FLEXI GENERAL",text:"FLEXI GENERAl"},{id:"MESSAID CARGO",text:"MESSAID CARGO"},{id:"T/S HAZ",text:"T/S HAZ"},{id:"T/S REEFER",text:"T/S REEFER"},{id:"OOG SPECIAL",text:"OOG SPECIAL"},{id:"GWADAR",text:"GWADAR"},
                {id:"WET BLUE SHIPMENTS",text:"WET BLUE SHIPMENTS"},{id:"MIXED IMCO",text:"MIXED IMCO"},{id:"REEFER+OOG",text:"REEFER+OOG"},{id:"JV TBL",text:"JV TBL"},{id:"PALLET WIDE",text:"PALLET WIDE"},{id:"QATALUM CARGO",text:"QATALUM CARGO"},{id:"REEFER SPECIAL RATE",text:"REEFER SPECIAL RATE"},{id:"T/S ON CUSTOMER ACCOUNT",text:"T/S ON CUSTOMER ACCOUNT"},{id:"BITUTAINER",text:"BITUTAINER"},{id:"BOROUGE",text:"BOROUGE"},{id:"T/S REEFER AND IMCO",text:"T/S REEFER AND IMCO"},
                {id:"ANIMAL FEED",text:"ANIMAL FEED"},{id:"LUMPSUM",text:"LUMPSUM"},{id:"IKEA BIZ",text:"IKEA BIZ"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO"},
                {id:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"},
        		{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"},
        		{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"},
        		{id:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"}];
        $scope.containerTypeList=data;

        data = {};
        data = [{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"JV TBL",text:"JV TBL"}];
        $scope.containerTypeBillingList=data;
    }

	$scope.currencyList=[];
     var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
        
    $scope.currencyList.push(currList);
    
    $scope.quotation = {
        vessel : '',
        quotationType : '',
        quotationNo : '',
        currencyCode : 'USD',
        voyage : '',
        mloCode : '',
        mlo : '',
        custEmailId:'',
        payerList:[],
        charges : [],
        tendershare:0,
        teus:0,
        projVolume:0,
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
        
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.quotation.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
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
							if ($scope.quotation.files == undefined || $scope.quotation.files == null || $scope.quotation.files == '') {
								$scope.quotation.files = [];
							}
							$scope.quotation.files.push({
								filename: $scope.excelfile.name,
								filepath: '', quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

    }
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
    $scope.disabled=false;
    $scope.editdata = function() {
        $scope.mloMaster = [];

        $scope.getQuotationType();
        $scope.getTermsOfShipment();

        $scope.id = $stateParams.quotationNo;
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;

            $http.get('app/TransQuot/getVessel').success(function(datas) {
                $scope.vesselList = datas;
                $scope.defaultvesselList = angular.copy($scope.vesselList);

                $http.get('app/Quotation/getPayementCenter').success(function(datas) {
                    $scope.paymentcenter = datas.lQuotationBean;

                    $http.get('app/customerRateRequest/getSector').success(function(datas) {
                        $scope.sectorList = datas.commonUtilityBean;

                        $http.post('app/customerRateRequest/viewModifyRateforCustomer', $scope.id).success(function(datas) {
                            $scope.quotations = datas.lQuotationBean[0];
                            $scope.quotation = {
                                vessel : '',
                                quotationType : '',
                                voyage : '',
                                mloCode : '',
                                payerList:[],
                                custEmailId:'',
                                tendershare:0,
                                teus:0,
                                projVolume:0,
                                containerType:'',
                                modeofcrr:'',
                                charges : [ {
                                    chargesDetails : [ {
                                        termsofshipment : 'FIFO',
                                        portList : [],
                                        payerList : [],
                                        payment : '',
                                        service : '',
                                        pol : '',
                                        pod : '',
                                        payer : '',
                                        subValidfroms : '',
                                        subValidTos : '',
                                        slotloss : 0.0,
                                        reqStatus:'',
                                        phcpayer:'',
                                        thcqahmdpayer:'',
                                        thcjeapayer:'',
                                        thcuqrpayer:'',
                                        ipapayer:'',
                                        qty1:0,
                                        qty2:0,
                                        qty3:0,
                                        rate1:0,
                                        rate2:0,
                                        rate3:0,
                                        trans:false
                                    } ]
                                } ]
                            }

                            $scope.quotation.mloName = $scope.quotations.mloName;
                            $scope.quotation.dataOfIssues = $scope.quotations.dataOfIssue;
                            $scope.quotation.paymentTerms = $scope.quotations.paymentTerms;
                            $scope.quotation.currencyCode = $scope.quotations.currencyCode;
                            $scope.quotation.quotationType = $scope.quotations.quotationType;
                            $scope.quotation.mloCode = $scope.quotations.mloCode;
                            $scope.quotation.vessel = $scope.quotations.vessel;
                            $scope.quotation.payerList = $scope.quotations.payerList;
                            $scope.quotation.approveby=$scope.quotations.approveby;
                            $scope.quotation.custEmailId=$scope.quotations.custEmailId;
                            $scope.quotation.tendershare=$scope.quotations.tendershare;
                            $scope.quotation.teus=$scope.quotations.teus;
                            $scope.quotation.projVolume=$scope.quotations.projVolume;
                            $scope.quotation.subslot = $scope.quotations.subslot;
                            $scope.quotation.containerType=$scope.quotations.containerType;
                            $scope.quotation.containerTypeBilling=$scope.quotations.containerTypeBilling;
                            $scope.quotation.files=$scope.quotations.files;
                            $scope.quotation.woNo=$scope.quotations.woNo;
                            $scope.quotation.customerapprovedate=$scope.quotations.customerapprovedate;
                            $scope.quotation.charges = [ {
                                chargesDetails : []
                            } ];
                            if ($scope.quotations.vessel != null && $scope.quotations.vessel != undefined && $scope.quotations.vessel != '') {
                                $http.get('app/commonUtility/voyageList?vesselCode='+$scope.quotations.vessel).success(function(datas) {
                                    $scope.voyageList = datas;
                                    $scope.voyage = $scope.quotations.voyage;
                                    var obj = $filter('filter')($scope.voyageList, {
                                        id : $scope.quotations.voyage
                                    },true);
                                    $scope.quotation.voyage = $scope.quotations.voyage;
                                }).error(function(data) {

                                });
                            }
                            angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

                                var table = {
                                    select : '',
                                    service : chargesDetail.sectorCode,
                                    pol : chargesDetail.pol,
                                    pod : chargesDetail.pod,
                                    payer : chargesDetail.payerCode,
                                    subValidfroms : chargesDetail.validFrom,
                                    subValidTos : chargesDetail.validTill,
                                    handson : chargesDetail.handson,
                                    remarks : chargesDetail.remarks,
                                    payment : chargesDetail.payment,
                                    termsofshipment : chargesDetail.termsofshipment,                                    
                                    portList : chargesDetail.portList,
                                    payerList : chargesDetail.payerList,
                                    slotloss : chargesDetail.slotloss,
                                    disabled:false,
                                    reqStatus:chargesDetail.reqStatus,
                                    phcpayer:chargesDetail.phcpayer,
                                    thcqahmdpayer :chargesDetail.thcqahmdpayer,
                                    thcjeapayer:chargesDetail.thcjeapayer,
                                    thcuqrpayer:chargesDetail.thcuqrpayer,
                                    ipapayer:chargesDetail.ipapayer,
                                    qty1:chargesDetail.qty1,
                                    qty2:chargesDetail.qty2,
                                    qty3:chargesDetail.qty3,
                                    rate1:chargesDetail.rate1,
                                    rate2:chargesDetail.rate2,
                                    rate3:chargesDetail.rate3,
                                    trans:chargesDetail.trans,
                                    pricingremarks:chargesDetail.pricingremarks,
                                    
                                }
                                
                                if(chargesDetail.reqStatus != 'WAITING'){
                                    table.disabled=true;
                                }
                                
                                var size = [];
                                $scope.quotation.charges[0].chargesDetails.push(table);

                            });
                            $http.get('app/Quotation/handsonData').success(function(datas) {
                                if (datas.success == true) {
                                    var data = datas.ldata;
                                    $scope.surcharge = data[0].surchargeDefault;
                                    $scope.surchargesData = data[0].surchargeDefault;
                                    $scope.defaultdata = angular.copy($scope.surchargesData);
                                    $scope.container = data[0].container;
                                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                                    angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

                                        $scope.quotation.charges[0].chargesDetails[index].payer = $scope.quotations.charges[0].chargesDetails[index].payerCode;
                                        $scope.quotation.voyage = $scope.quotations.voyage;
   
                                        hideActivePapers(index, 'handson', chargesDetail.handson, $scope.container,chargesDetail.approveby);
                                        $('#subValidToDate' + index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                            minDate: "01/01/2015"
                                        })
                                        $("#subValidToDate" + index).on("dp.change", function(e) {
                                            var from = $("#subValidfrom" + index).val();
                                            var date = from.split("/");
                                            from = new Date(date[2], date[1] - 1, date[0]);
                                            var to = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid To greater then  Valid From");
                                                $("#subValidTo" + index).val('');
                                            }
                                        
                                            $scope.quotation.charges[0].chargesDetails[index].subValidTos=$("#subValidTo" + index).val();
                                        });
                                        $('#subValidfromDate' + index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                            minDate: "01/01/2015"
                                        })
                                        $("#subValidfromDate" + index).on("dp.change", function(e) {
                                            var to = $("#subValidTo" + index).val();
                                            var date = to.split("/");
                                            to = new Date(date[2], date[1] - 1, date[0]);

                                            var from = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid From less then  Valid To");
                                                $("#subValidfrom" + index).val('');

                                            }
                                            $scope.quotation.charges[0].chargesDetails[index].subValidfroms=$("#subValidfrom" + index).val();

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
        }).error(function(data) {

        });
        }).error(function(data) {

        });

    }
    
    
	$scope.$watch("quotation.quotationType + '|' + quotation.charges[0].chargesDetails[0].pol", function(newValue, oldValue) {
		if ($scope.quotation.quotationType === 'ONEOFF' && $scope.quotation.voyage && $scope.quotation.charges[0].chargesDetails[0].pol) {
			$http.post('app/customerRateRequest/getValidDateRange', {
				voyage: $scope.quotation.voyage,
				pol: $scope.quotation.charges[0].chargesDetails[0].pol
			}).success(function(data) {
				if (data.eta && data.etd) {
					$scope.quotation.charges[0].chargesDetails[0].subValidfroms = data.eta;
					$scope.quotation.charges[0].chargesDetails[0].subValidTos = data.etd;
				}
			});
		}
	});
	
	$scope.$watch("quotation.voyage", function(newValue, oldValue) {
		if ($scope.quotation.voyage) {
			$http.post('app/customerRateRequest/getSector', {
				voyage: $scope.quotation.voyage
			}).success(function(data) {
				if (data.sectorCode) {
					$scope.quotation.charges[0].chargesDetails[0].service = data.sectorCode;
				}
			});
		}
	});



	    

	
    $scope.mloList = [];
    $scope.$watch('quotation.mloCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if ($scope.mloList.length > 0) {
                var obj = $filter('filter')($scope.mloList, {
                    id : newValue
                },true);
                $scope.quotation.paymentTerms = obj[0].paymentTerms;
            }
            $scope.payerPorts = {
                    mloCode : newValue,
                    pol : '',
                    pod : ''
                }
           
                $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {

                    $scope.quotation.payerList = payerPortsdata.lQuotationBean;

                }).error(function(data) {

                });
            $http.post('app/customerRateRequest/getPhcPort', newValue).success(function(payerPortsdata) {

                $scope.payerList = payerPortsdata.lQuotationBean;

            }).error(function(data) {

            });
             angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                $scope.payerPorts = {
                    mloCode : newValue,
                    pol : row.pol,
                    pod : row.pod,
                    quotationNo:$stateParams.quotationNo
                }
                handpervQuot(index,$scope.payerPorts)

           });

        } else {
            if ($scope.quotation.charges.length == 1) {
                angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                    $scope.quotation.charges[0].chargesDetails[index].payerList = [];
                    $scope.quotation.charges[0].chargesDetails[index].payer = '';
                });
            }

        }

    });

    function handpervQuot(index, payerPorts) {
        $http.post('app/qTariff/getPerviousQuotation', payerPorts).success(function(payerPortsdata) {

            var $container = $("#handsonPrev" + index);
            var type = "";
            if (payerPortsdata.ldata.length > 0) {
                type = payerPortsdata.ldata[0].QUOT
            }
            $container.handsontable({
                data : payerPortsdata.ldata,
                colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
                columns : [ {

                    "data" : "Type",
                    readOnly : true

                }, {
                    "data" : "M20",
                    readOnly : true

                }, {
                    "data" : "M40",
                    readOnly : true

                }, {
                    "data" : "M45",
                    readOnly : true

                }, {
                    "data" : "D20",
                    readOnly : true

                }, {
                    "data" : "D40",
                    readOnly : true

                }, {
                    "data" : "D45",
                    readOnly : true

                } ],
                cells : function(r, c, prop) {
                    var cellProperties = {};
                    cellProperties.readOnly = true;
                    return cellProperties;
                }
            });

        }).error(function(data) {

        });
    }
    
    $scope.payerList =[];
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var todayDate = dd + '/' + mm + '/' + yyyy;
    
    $scope.dropdownValue = function() {
        $scope.edit = false;

        $scope.quotation = {
            vessel : '',
            quotationType : '',
            voyage : '',
            mloCode : '',
            customerapprovedate:'',
            payerList:[],
           custEmailId:'',
           tendershare:0,
           teus:0,
           projVolume:0,
           containerType:'',
           modeofcrr:'',
            charges : [ {
                chargesDetails : [ {
                    termsofshipment : 'FIFO',
                    portList : [],
                    payerList : [],
                    payment : '',
                    service : '',
                    pol : '',
                    pod : '',
                    payer : '',
                    subValidfroms : todayDate,
                    subValidTos : todayDate,
                    slotloss : 0.0,
                    reqStatus:'WAITING',
                    phcpayer:''  ,
                    thcqahmdpayer :'',
                    thcjeapayer:'',
                    thcuqrpayer:'',
                    ipapayer:'',
                    qty1:0,
                    qty2:0,
                    qty3:0,
                    rate1:0,
                    rate2:0,
                    rate3:0,
                    trans:false
                } ]
            } ]
        }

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
		$scope.quotation.currencyCode = 'USD';
        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/customerRateRequest/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
       
            
        }).error(function(data) {

        });
        $http.get('app/Quotation/getPayementCenter').success(function(datas) {
            $scope.paymentcenter = datas.lQuotationBean;
        }).error(function(data) {

        });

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

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[0].portList = datas.lQuotationBean;

                }).error(function(data) {

                });
                $http.get('app/customerRateRequest/polport').success(function(datas) {
                    
                    $scope.quotation.charges[0].chargesDetails[0].polportList = datas.commonUtilityBean; 

                }).error(function(data) {

                });

                hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container,'');
                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('')
                    }
                    
                    $scope.quotation.charges[0].chargesDetails[0].subValidTos=$("#subValidTo0").val();

                });
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('')
                    }
                    $scope.quotation.charges[0].chargesDetails[0].subValidfroms=$("#subValidfrom0").val();
                   
                });

            }
        }).error(function(data) {

        });

    }
    
    $scope.validateDuplicateCRR = function(callback) {
        $http.post('app/customerRateRequest/checkDuplicateCRR', $scope.quotation).success(function(data) {
            if (data.success) {
                callback(); // Proceed if no duplicate
            } else {
                logger.logError(data.message);
                // Re-enable buttons if they were disabled
                $('#quotationsave').attr('disabled', false);
                $('#updatebutton').attr('disabled', false);
                $('#acceptbutton').attr('disabled', false);
            }
        }).error(function() {
            logger.logError("Error occurred during duplicate check.");
        });
    };
    
    $scope.submitupdate = function(transQuotForm) {

        
        var alertmsg=$scope.checkValidation();
        
        if($scope.checkundefined(alertmsg)){
            $scope.update(transQuotForm);            
        }else{
            logger.logError(alertmsg);
        }
        
/*        if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.update(transQuotForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }*/
    };
    $scope.submitAccept = function(transQuotForm) {        
        var alertmsg=$scope.checkValidation();        
        var msg="";
        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {       
            if($scope.checkundefined(chargesDetail.payer)){
                msg=msg+"<li>Row :"+(index+1)+"# PAYER :Field is required.</li>";
                }
        });
        if(!$scope.checkundefined(alertmsg)){
            alertmsg= msg;
        }
        
        if($scope.checkundefined(alertmsg)){
            $scope.updateAccept(transQuotForm);            
        }else{
            logger.logError(alertmsg);
        }
         
    };
    $scope.updateAccept = function() {


        var quotation = $scope.quotation;
        var s1 = "";

        var mlo = $scope.quotation.mloCode;
        $scope.validated = true;
        var invalid=false;
        var msg='';
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.pod ==row.pod && subrow.payer ==row.payer && subrow.service ==row.service ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        invalid=true;
                    }
                }
            });
            
        });
        if(invalid){
            logger.logError(msg);
            return false;
        }
        var dohvalid=false,uqrvalid=false,bbovalid=false,mesvalid=false,sudvalid=false;
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            
            row.updatedhistory=row.updatedhistory;
            
            if($scope.checkundefined(row.handson.length) || row.handson.length == 0 || row.handson[0].Type ==''||row.handson[0].Type ==null) {
				dohvalid = true;
				msg = "Please add charges or add NIL charges";
			}
            if(!row.disabled){
                angular.forEach(gtJSON, function(handson, handId) {
                    if(handson.Type=='OF' && (handson.M20==undefined || handson.M20==null || handson.M20==0)
                            && (handson.M40==undefined || handson.M40==null || handson.M40==0)
                            && (handson.M45==undefined || handson.M45==null || handson.M45==0)
                            && (handson.D20==undefined || handson.D20==null || handson.D20==0)
                            && (handson.D40==undefined || handson.D40==null || handson.D40==0)
                            && (handson.D45==undefined || handson.D45==null || handson.D45==0)){
                        dohvalid=true;
                        msg="Please add OF charges";
                    }
                    
                })
                
                if (row.pol == 'QADOH' || row.pod == 'QADOH'){
                    dohvalid=true;
                    msg="Please add THC charges"
                }
                if (row.pol == 'SOBBO' || row.pod == 'SOBBO'){
                    bbovalid=true;
                    msg="Please add THC charges"
                }
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    uqrvalid = true; 
                    msg="Please add THC charges"
                }
                if (row.pol == 'QAMES' || row.pod == 'QAMES'){
                    mesvalid=true;
                    msg="Please add THC charges"
                }
                if (row.pol == 'SDPZU' || row.pod == 'SDPZU'){
                    sudvalid=true;
                    msg="Please add THC charges"
                }
            if (row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO' || row.pol == 'QAMES' || row.pod == 'QAMES' || row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                
                
                if(row.pol == 'QADOH' || row.pod == 'QADOH' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT DOHA' ){                            
                            dohvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT DOHA' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            dohvalid = true;                       
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SOBBO' || row.pod == 'SOBBO' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='BERBERRA THC' ){ 
                            bbovalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='BERBERRA THC' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            bbovalid = true;                       
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT UMMQASR' ){                           
                            uqrvalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT UMMQASR' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            uqrvalid = true;                       
                            msg = "Please add charges for  THC AT UMMQASR Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'QAMES' || row.pod == 'QAMES' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT MESAIEED' ){                            
                            mesvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT MESAIEED' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            mesvalid = true;                       
                            msg = "Please add charges for  THC AT MESAIEED Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SDPZU' || row.pod == 'SDPZU' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT PORT SUDAN' ){                            
                            sudvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT PORT SUDAN' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            sudvalid = true;                       
                            msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                        }
                        
                    });
                }
                
                
            }
        }
        });
        var rvalid=false;
        var html="";
 angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            $scope.obj={
                    mlo:$scope.quotation.mloCode,
                    pol:row.pol,
                    pod:row.pod
            }
           
            
            row.status="WAITING";
            row.autoapprove='N';
                    angular.forEach(gtJSON, function(json, maidx) {
                        
                        if(json.Type!=null && json.Type=='OF'){
                            
                            var mloCategory = $filter('filter')($scope.mloList, {
                                id : $scope.quotation.mloCode
                            },true);
                           
                            var company='C0001';
                            if(!$scope.checkundefined(row.service)){
                                var checkdta = $filter('filter')($scope.sectorList, {
                                    id : row.service
                                },true);
                                if(checkdta !=undefined && checkdta.length !=0){
                                    company=checkdta[0].baseCompany
                                }
                            }
                            var  dats =[];
                            if(company=='C0003'  && $scope.userDetails.userId!='E640' && $scope.userDetails.userId!='E1447' && 
                                    $scope.userDetails.userId!='E557' && $scope.userDetails.userId!='E461' && $scope.userDetails.userId!='E792'
                                        && $scope.userDetails.userId!='E276'){
                                dats = $filter('filter')($scope.ratecontrolList, {
                                   pol:row.pol,pod:row.pod
                                },true);
                            }
                            
                            if(dats !=undefined && dats.length !=0){
                                var date = row.subValidfroms.split("/");
                                var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                                date = row.subValidTos.split("/");
                                var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                                
                                var date = dats[0].fromdate.split("/");
                                var fromdate = new Date(date[2], date[1] - 1, date[0]);
                                date =dats[0].todate.split("/");
                                var todate = new Date(date[2], date[1] - 1, date[0]);
                                
                                
                                
                                
                            }
                           
                        
                            if(dats ==undefined || dats.length ==0){
                                row.status="WAITING";
                                row.autoapprove='N'
                            }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                                row.status="WAITING";
                                row.autoapprove='N'
                            }
                            else{
                                if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                        && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                        (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                        &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                                       && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                               &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                                 )  {
                                    row.status="ACCEPTED"
                                    row.autoapprove="Y"
                                }else{
                                    //rvalid=true;
                                }
                            if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                                    dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                                    
                            || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                            dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                                var maxvalue=0;
                                var minvalue=0;
                                var raterequ=0;
                                if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                                    maxvalue=dats[0].m20ceil;
                                    minvalue=dats[0].m20floor;
                                    raterequ=json.M20;
                                }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                                    maxvalue=dats[0].m40ceil;
                                    minvalue=dats[0].m40floor;
                                    raterequ=json.M40;
                                }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                                    maxvalue=dats[0].m45ceil;
                                    minvalue=dats[0].m45floor;
                                    raterequ=json.M45;
                                }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                                    maxvalue=dats[0].d20ceil;
                                    minvalue=dats[0].d20floor;
                                    raterequ=json.D20;
                                }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                                    maxvalue=dats[0].d40ceil;
                                    minvalue=dats[0].d40floor;
                                    raterequ=json.D40;
                                }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                                    maxvalue=dats[0].d45ceil;
                                    minvalue=dats[0].d45floor;
                                    raterequ=json.D40;
                                }
                                
                                
                                
                               html=html+"<tr>"+
                                "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                                "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                                "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                                "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                                "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                                "<tr><td  > <b>POD </b>" +row.pod+ "</td></tr>";                          
                                 
                                
                               // rvalid = true;
                                msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                            }
                            }

                        }
                    
                });
          
            
        });
 if(rvalid){
     ngDialog.openConfirm({            
         template:
             
' <div class="modal-header">CONFIRMATION</div> '+
             '  <div class="row"> '+
             '  <div class="col-lg-12"> '+
             '   <div class="col-lg-12"> '+
             '  OF Rate less than  rate control rate.Do you want to Continue? '+
             '    </div> '+
             '   </div>  '+
             '  </div> '+
             '  <div class="modal-footer">'+

             '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
             '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
             '  </div>'
              ,
         plain: true,
         scope:$scope           
     }).then(function(value){
         rvalid = false;          



         $scope.quotation.mlo = '';

         $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
         console.log(quotation);
         $scope.quotation.quotationNo = $scope.id;
         $('#acceptbutton').attr('disabled', true);
         $scope.validateDuplicateCRR(function() {
         $http.post('app/customerRateRequest/updateWithAccept', $scope.quotation).success(function(data) {

             if (data.success == true) {
                
                 if ($scope.files.length > 0) {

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
                         var frmData1 = new FormData();
                         frmData1.append("file", files);
                         frmData1.append("quotation", data.lQuotationBean[0].newQuot);
                         $.ajax({
                             type : "POST",
                             url : "app/Quotation/saveuploadfile",
                             data : frmData1,
                             contentType : false,
                             processData : false,
                             success : function(result) {
                             }
                         });
                     });
                     $('#acceptbutton').attr('disabled', false);
                     logger.logSuccess("Quotation created Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }else{
	                 $('#acceptbutton').attr('disabled', false);
                     logger.logSuccess("Quotation created Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }
                $('#acceptbutton').attr('disabled', false);
                 
                 
             } else {
	             $('#acceptbutton').attr('disabled', false);
                 logger.logError(data.message);
             }

         }).error(function(data) {
	         $('#acceptbutton').attr('disabled', false);
             logger.logError("Error Please Try Again");
         });  
     
         });
     },function(reject){
         console.log(reject);
         
         
     });
 
 }else{
     
  
        if (bbovalid || uqrvalid || dohvalid || rvalid || mesvalid || sudvalid) {
            logger.logError(msg);
        }else{
            $scope.quotation.mlo = '';

            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            $scope.quotation.quotationNo = $scope.id
            if ($scope.quotation.files.length > 0) {
	          if ($scope.quotation.customerapprovedate !== '' && typeof $scope.quotation.customerapprovedate !== 'undefined' && $scope.quotation.customerapprovedate !== null) {
               $('#acceptbutton').attr('disabled', true);
               $scope.validateDuplicateCRR(function() {
               $http.post('app/customerRateRequest/updateWithAccept', $scope.quotation).success(function(data) {

                if (data.success == true) {
                    if ($scope.quotation.files.length > 0) {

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
                            var frmData1 = new FormData();
                            frmData1.append("file", files);
                            frmData1.append("quotation", data.lQuotationBean[0].newQuot);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData1,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });
                        $('#acceptbutton').attr('disabled', false);
                        logger.logSuccess("Quotation created Successfully");
                        $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                      
                    }else{
	                    $('#acceptbutton').attr('disabled', false);
                        logger.logSuccess("Quotation created Successfully");
                        $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                      
                    }
                } else {
	                $('#acceptbutton').attr('disabled', false);
                    logger.logError(data.message);
                }
                   $('#acceptbutton').attr('disabled', false);

            }).error(function(data) {
	            $('#acceptbutton').attr('disabled', false);
                logger.logError("Error Please Try Again");
            });
               
               });
               } else {
                    logger.logError("Approval Date Mandatory.Quotation Not Saved");
                } 
            } else {
                    logger.logError("File Upload Mandatory.Quotation Not Saved");
                } 
        }
    }
       
    
    
    }
    $scope.update = function() {
        var quotation = $scope.quotation;
        var s1 = "";

        var mlo = $scope.quotation.mloCode;
        $scope.validated = true;
        var invalid=false;
        var msg='';
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.pod ==row.pod && subrow.payer ==row.payer && subrow.service ==row.service ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        invalid=true;
                    }
                }
            });
            
        });
        if(invalid){
            logger.logError(msg);
            return false;
        }
        var dohvalid=false,uqrvalid=false,bbovalid=false,mesvalid=false,sudvalid=false;
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            
            row.updatedhistory=row.updatedhistory;
            
            if($scope.checkundefined(row.handson.length) || row.handson.length == 0 || row.handson[0].Type ==''||row.handson[0].Type ==null) {
				dohvalid = true;
				msg = "Please add charges or add NIL charges";
			}
            if(!row.disabled){
                angular.forEach(gtJSON, function(handson, handId) {
                    if(handson.Type=='OF' && (handson.M20==undefined || handson.M20==null || handson.M20==0)
                            && (handson.M40==undefined || handson.M40==null || handson.M40==0)
                            && (handson.M45==undefined || handson.M45==null || handson.M45==0)
                            && (handson.D20==undefined || handson.D20==null || handson.D20==0)
                            && (handson.D40==undefined || handson.D40==null || handson.D40==0)
                            && (handson.D45==undefined || handson.D45==null || handson.D45==0)){
                        dohvalid=true;
                        msg="Please add OF charges";
                    }
                    
                })
                
                if (row.pol == 'QADOH' || row.pod == 'QADOH'){
                    dohvalid=true;
                    msg="Please add THC charges"
                }
                if (row.pol == 'SOBBO' || row.pod == 'SOBBO'){
                    bbovalid=true;
                    msg="Please add THC charges"
                }
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    uqrvalid = true; 
                    msg="Please add THC charges"
                }
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }
               
                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }    
               
                if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                    mesvalid = true;
                    msg = "Please add THC charges"
                }    
               
                if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                    sudvalid = true;
                    msg = "Please add THC charges"
                }    

            if (row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO' || row.pol == 'CNSHA' || row.pod == 'CNSHA' || row.pol == 'CNNGB' || row.pod == 'CNNGB'  || row.pol == 'QAMES' || row.pod == 'QAMES' || row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                
                
                if(row.pol == 'QADOH' || row.pod == 'QADOH' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT DOHA' ){                            
                            dohvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT DOHA' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            dohvalid = true;                       
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SOBBO' || row.pod == 'SOBBO' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='BERBERRA THC' ){ 
                            bbovalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='BERBERRA THC' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            bbovalid = true;                       
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT UMMQASR' ){                           
                            uqrvalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT UMMQASR' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            uqrvalid = true;                       
                            msg = "Please add charges for  THC AT UMMQASR Surcharge";
                        }
                        
                    });
                }
                
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    debugger;
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT SHANGHAI Surcharge";
                        }

                    });
                }

                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    debugger;
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT NINGBO') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT NINGBO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT NINGBO Surcharge";
                        }

                    });
                }    
                
                if(row.pol == 'QAMES' || row.pod == 'QAMES' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT MESAIEED' ){                            
                            mesvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT MESAIEED' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            mesvalid = true;                       
                            msg = "Please add charges for  THC AT MESAIEED Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SDPZU' || row.pod == 'SDPZU' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT PORT SUDAN' ){                            
                            sudvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT PORT SUDAN' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            sudvalid = true;                       
                            msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                        }
                        
                    });
                }
                
            }
        }
        });
        var rvalid=false;
        var html="";
 angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            $scope.obj={
                    mlo:$scope.quotation.mloCode,
                    pol:row.pol,
                    pod:row.pod
            }
           
            
            row.status="WAITING";
            row.autoapprove='N';
                    angular.forEach(gtJSON, function(json, maidx) {
                        
                        if(json.Type!=null && json.Type=='OF'){
                            
                            var mloCategory = $filter('filter')($scope.mloList, {
                                id : $scope.quotation.mloCode
                            },true);
                           
                            var company='C0001';
                            if(!$scope.checkundefined(row.service)){
                                var checkdta = $filter('filter')($scope.sectorList, {
                                    id : row.service
                                },true);
                                if(checkdta !=undefined && checkdta.length !=0){
                                    company=checkdta[0].baseCompany
                                }
                            }
                            var  dats =[];
                            if(company=='C0003'  && $scope.userDetails.userId!='E640' && $scope.userDetails.userId!='E1447' && 
                                    $scope.userDetails.userId!='E557' && $scope.userDetails.userId!='E461' && $scope.userDetails.userId!='E792'
                                        && $scope.userDetails.userId!='E276'){
                                dats = $filter('filter')($scope.ratecontrolList, {
                                   pol:row.pol,pod:row.pod
                                },true);
                            }
                            
                            if(dats !=undefined && dats.length !=0){
                                var date = row.subValidfroms.split("/");
                                var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                                date = row.subValidTos.split("/");
                                var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                                
                                var date = dats[0].fromdate.split("/");
                                var fromdate = new Date(date[2], date[1] - 1, date[0]);
                                date =dats[0].todate.split("/");
                                var todate = new Date(date[2], date[1] - 1, date[0]);
                                
                                
                                
                                
                            }
                           
                        
                            if(dats ==undefined || dats.length ==0){
                                row.status="WAITING";
                                row.autoapprove='N'
                            }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                                row.status="WAITING";
                                row.autoapprove='N'
                            }
                            else{
                                if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                        && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                        (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                        &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                                       && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                               &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                                 )  {
                                    row.status="ACCEPTED"
                                    row.autoapprove="Y"
                                }else{
                                    //rvalid=true;
                                }
                            if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                                    dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                                    
                            || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                            dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                                var maxvalue=0;
                                var minvalue=0;
                                var raterequ=0;
                                if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                                    maxvalue=dats[0].m20ceil;
                                    minvalue=dats[0].m20floor;
                                    raterequ=json.M20;
                                }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                                    maxvalue=dats[0].m40ceil;
                                    minvalue=dats[0].m40floor;
                                    raterequ=json.M40;
                                }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                                    maxvalue=dats[0].m45ceil;
                                    minvalue=dats[0].m45floor;
                                    raterequ=json.M45;
                                }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                                    maxvalue=dats[0].d20ceil;
                                    minvalue=dats[0].d20floor;
                                    raterequ=json.D20;
                                }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                                    maxvalue=dats[0].d40ceil;
                                    minvalue=dats[0].d40floor;
                                    raterequ=json.D40;
                                }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                                    maxvalue=dats[0].d45ceil;
                                    minvalue=dats[0].d45floor;
                                    raterequ=json.D40;
                                }
                                
                                
                                
                               html=html+"<tr>"+
                                "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                                "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                                "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                                "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                                "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                                "<tr><td  > <b>POD </b>" +row.pod+ "</td></tr>";                          
                                 
                                
                               // rvalid = true;
                                msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                            }
                            }

                        }
                    
                });
          
            
        });
 if(rvalid){
     ngDialog.openConfirm({            
         template:
             
' <div class="modal-header">CONFIRMATION</div> '+
             '  <div class="row"> '+
             '  <div class="col-lg-12"> '+
             '   <div class="col-lg-12"> '+
             '  OF Rate less than  rate control rate.Do you want to Continue? '+
             '    </div> '+
             '   </div>  '+
             '  </div> '+
             '  <div class="modal-footer">'+

             '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
             '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
             '  </div>'
              ,
         plain: true,
         scope:$scope           
     }).then(function(value){
         rvalid = false;          



         $scope.quotation.mlo = '';

         $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
         console.log(quotation);
         $scope.quotation.quotationNo = $scope.id
       		$('#updatebutton').attr('disabled', true);
         $scope.validateDuplicateCRR(function() {
         $http.post('app/customerRateRequest/updateRateforCustomer', $scope.quotation).success(function(data) {

             if (data.success == true) {
                
                 if ($scope.files.length > 0) {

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
                     $('#updatebutton').attr('disabled', false);
                     logger.logSuccess("Data Updated Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }else{
	                 $('#updatebutton').attr('disabled', false);
                     logger.logSuccess("Data Updated Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }
             
                 
       			$('#updatebutton').attr('disabled', false);
             } else {
       			 $('#updatebutton').attr('disabled', false);
                 logger.logError(data.message);
             }

         }).error(function(data) {
       		 $('#updatebutton').attr('disabled', false);
             logger.logError("Error Please Try Again");
         });  
         
         });
     
     
     },function(reject){
         console.log(reject);
         
         
     });
 
 }else{
     
  
        if (bbovalid || uqrvalid || dohvalid || rvalid || mesvalid || sudvalid) {
            logger.logError(msg);
        }else{
            $scope.quotation.mlo = '';

            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            $scope.quotation.quotationNo = $scope.id
       		$('#updatebutton').attr('disabled', true);
            $scope.validateDuplicateCRR(function() {
            $http.post('app/customerRateRequest/updateRateforCustomer', $scope.quotation).success(function(data) {

                if (data.success == true) {
                    if ($scope.files.length > 0) {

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
                        $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                      
                    }else{
                        logger.logSuccess("Data Updated Successfully");
                        $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                      
                    }
       				$('#updatebutton').attr('disabled', false);
                } else {
       				$('#updatebutton').attr('disabled', false);
                    logger.logError(data.message);
                }

            }).error(function(data) {
       			$('#updatebutton').attr('disabled', false);
                logger.logError("Error Please Try Again");
            });  
            });
        }
    }
       
    }
    $scope.functiondata = function() {
        $scope.id = $stateParams.quotationNo;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editdata();
            $scope.edit = true;
        } else {
            $scope.edit = false;
            $scope.dropdownValue();
        }
    }
    $scope.functiondata();
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var todayDate = dd + '/' + mm + '/' + yyyy;
    $scope.addRow = function(tables) {

        var chargedata = {
            termsofshipment : 'FIFO',
            portList : [],
            payerList : [],
            payment : '',
            service : '',
            pol : '',
            pod : '',
            payer : '',
            subValidfroms : todayDate,
            subValidTos : todayDate,
            slotloss : 0.0,
            reqStatus:'WAITING',
            qty1:0,
            qty2:0,
            qty3:0,
            rate1:0,
            rate2:0,
            rate3:0,
            trans:false
        }
        tables.chargesDetails.push(chargedata);
        var len = tables.chargesDetails.length;
        var ln = len - 1;
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[ln].portList = datas.lQuotationBean;
                }).error(function(data) {

                });
                
    $http.get('app/customerRateRequest/polport').success(function(datas) {
                    
                    $scope.quotation.charges[0].chargesDetails[ln].polportList = datas.commonUtilityBean; 

                }).error(function(data) {

                });

                hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container,'');
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidToDate" + ln).on("dp.change", function(e) {
                    var from = $("#subValidfrom" + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo" + ln).val('')
                    }
                    $scope.quotation.charges[0].chargesDetails[ln].subValidTos=$("#subValidTo" + ln).val();
                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidfromDate" + ln).on("dp.change", function(e) {
                    var to = $("#subValidTo" + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom" + ln).val('')
                    }
                    
                    $scope.quotation.charges[0].chargesDetails[ln].subValidfroms=$("#subValidfrom" + ln).val();
                    
                  
                    

                });
            }
        }).error(function(data) {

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

    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+ newValue).success(function(datas) {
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
    
    debugger;
    
    $scope.autoapprovel = false; 

    $scope.submit = function(transQuotForm) {

  var alertmsg=$scope.checkValidation();
        
        if($scope.checkundefined(alertmsg)){
            $scope.save(transQuotForm);            
        }else{
            logger.logError(alertmsg);
        }
       /* if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.save(transQuotForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }*/
    };
    $scope.cancel = function() {
        $location.path("/customerRateRequest/list");

    };
    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    
//    $http.post('app/dashboard/getUserObj').success(function(datas) { 
//        $scope.userDetails=datas;
//    }).error(function(datas) {
//    });
    
    
    $scope.isTradeTeam = false;
    var tradeteam = "M011,M012,M019";
    
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
        
        // Check if logged-in user is in the tradeteam list
        if(datas && datas.userId) {
            var tradeTeamArr = tradeteam.split(",");
            if(tradeTeamArr.indexOf(datas.userId) !== -1) {
                $scope.isTradeTeam = true;
            }
        }
    }).error(function(datas) {
    });
    
    
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
    }).error(function(datas) {
 });
    debugger;
    
    $scope.save = function() {
        var quotation = $scope.quotation;
        var s1 = "";
        var dohvalid=false,uqrvalid=false,bbovalid=false,mesvalid=false,sudvalid=false;
        $scope.validated = true;
        var invalid = false;
        var msg = "";
        $scope.quotation.modeofcrr='S';
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.pod ==row.pod && subrow.payer ==row.payer && subrow.service ==row.service ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        invalid=true;
                    }
                }
            });
            
        });
        if(invalid){
            logger.logError(msg);
            return false;
        }
        
        
        
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            row.updatedhistory='';
            
             debugger;
             
            if($scope.checkundefined(row.handson.length) || row.handson.length == 0 || row.handson[0].Type ==''||row.handson[0].Type ==null) {
				dohvalid = true;
				msg = "Please add charges or add NIL charges";
			}
            
            if(!dohvalid){
            
            angular.forEach(gtJSON, function(handson, handId) {
                if(handson.Type=='OF' && (handson.M20==undefined || handson.M20==null || handson.M20==0)
                        && (handson.M40==undefined || handson.M40==null || handson.M40==0)
                        && (handson.M45==undefined || handson.M45==null || handson.M45==0)
                        && (handson.D20==undefined || handson.D20==null || handson.D20==0)
                        && (handson.D40==undefined || handson.D40==null || handson.D40==0)
                        && (handson.D45==undefined || handson.D45==null || handson.D45==0)){
                    //dohvalid=true;
                    //msg="Please add OF charges";
                    

                    
                    if(($scope.quotation.containerType=='BREAKBULK' || $scope.quotation.containerType=='LUMPSUM') && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')){
                        dohvalid = true;
                        msg = "Please add OF charges";
                    }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')) {
                        dohvalid = true;
                        msg = "Please add OF charges";
                    }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                        dohvalid = true;
                        msg = " NIL value not allow for OF charge";
                    }else if(handson.Type == 'OF' &&  $scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                        dohvalid = true;
                        msg = " NIL value not allow for OF charge";
                    }
                
                    
                }
        
            })
            
            }
            if (row.pol == 'QADOH' || row.pod == 'QADOH'){
                dohvalid=true;
                msg="Please add THC charges"
            }
            if (row.pol == 'SOBBO' || row.pod == 'SOBBO'){
                bbovalid=true;
                msg="Please add THC charges"
            }
            if(row.pol == 'UQR' || row.pod == 'UQR' ){
                uqrvalid = true; 
                msg="Please add THC charges"
            }
            if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
           
            if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                dohvalid = true;
                msg = "Please add THC charges"
            }    
            if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                mesvalid = true;
                msg = "Please add THC charges"
            }    
            if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                sudvalid = true;
                msg = "Please add THC charges"
            }    

            
            if (row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO' || row.pol == 'CNSHA' || row.pod == 'CNSHA' || row.pol == 'CNNGB' || row.pod == 'CNNGB' || row.pol == 'QAMES' || row.pod == 'QAMES' || row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                
                
                if(row.pol == 'QADOH' || row.pod == 'QADOH' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT DOHA' ){                            
                            dohvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT DOHA' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            dohvalid = true;                       
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SOBBO' || row.pod == 'SOBBO' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='BERBERRA THC' ){ 
                            bbovalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='BERBERRA THC' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            bbovalid = true;                       
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT UMMQASR' ){                           
                            uqrvalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT UMMQASR' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            uqrvalid = true;                       
                            msg = "Please add charges for  THC AT UMMQASR Surcharge";
                        }
                        
                    });
                }
                
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    debugger;
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT SHANGHAI Surcharge";
                        }

                    });
                }
                
                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    debugger;
                    angular.forEach(gtJSON, function(json, jsindex) {
                    if (json.Type != null && json.Type.trim() == 'THC AT NINGBO') {
                    dohvalid = false;

                    }

                    if (json.Type != null && json.Type.trim() == 'THC AT NINGBO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                    dohvalid = true;
                    msg = "Please add charges for THC AT NINGBO Surcharge";
                    }

                    });
                    }
                
                if(row.pol == 'QAMES' || row.pod == 'QAMES' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT MESAIEED' ){                            
                            mesvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT MESAIEED' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            mesvalid = true;                       
                            msg = "Please add charges for  THC AT MESAIEED Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SDPZU' || row.pod == 'SDPZU' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT PORT SUDAN' ){                            
                            sudvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT PORT SUDAN' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            sudvalid = true;                       
                            msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                        }
                        
                    });
                }

            }
        });
        var rvalid=false;
        var html="";
 angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
     
     var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
     var gtJSON = JSON.parse(gtdata);
     $scope.obj={
             mlo:$scope.quotation.mloCode,
             pol:row.pol,
             pod:row.pod
     }
     row.autoapprove='N'
     row.status="WAITING";
             angular.forEach(gtJSON, function(json, maidx) {
                 
                 if(json.Type!=null && json.Type=='OF'){
                     
                     var mloCategory = $filter('filter')($scope.mloList, {
                         id : $scope.quotation.mloCode
                     });
                     var company='C0001';
                     if(row.service  !='' && row.service!=undefined && row.service !=null  ){
                         var checkdta = $filter('filter')($scope.sectorList, {
                             id : row.service
                         },true);
                         if(checkdta !=undefined && checkdta.length !=0){
                             company=checkdta[0].baseCompany
                         }
                     }
                    
                     
                     
                     var dats =  [];
                     
                     if(company=='C0003' && $scope.userDetails.userId!='E640' && $scope.userDetails.userId!='E1447' && 
                             $scope.userDetails.userId!='E557' && $scope.userDetails.userId!='E461' && $scope.userDetails.userId!='E792'
                                 && $scope.userDetails.userId!='E276'){
                         dats = $filter('filter')($scope.ratecontrolList, {
                            pol:row.pol,pod:row.pod
                         });
                     }
                     if(dats !=undefined && dats.length !=0){
                         var date = row.subValidfroms.split("/");
                         var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                         date = row.subValidTos.split("/");
                         var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                         
                         var date = dats[0].fromdate.split("/");
                         var fromdate = new Date(date[2], date[1] - 1, date[0]);
                         date =dats[0].todate.split("/");
                         var todate = new Date(date[2], date[1] - 1, date[0]);
                         
                         
                         
                         
                     }
                     if(dats ==undefined || dats.length ==0){                        
                         row.status="WAITING";
                         row.autoapprove='N'
                     }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                         row.status="WAITING";
                         row.autoapprove='N'
                     }else{
                         
                         if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                 && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                 (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                 &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                                && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                        &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                          )  {
                             row.status="ACCEPTED"
                                 row.autoapprove='Y'
                         }else{
                           //  rvalid=true;
                         }
                         if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                                 dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                                 
                         || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                         dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                             var maxvalue=0;
                             var minvalue=0;
                             var raterequ=0;
                             if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                                 maxvalue=dats[0].m20ceil;
                                 minvalue=dats[0].m20floor;
                                 raterequ=json.M20;
                             }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                                 maxvalue=dats[0].m40ceil;
                                 minvalue=dats[0].m40floor;
                                 raterequ=json.M40;
                             }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                                 maxvalue=dats[0].m45ceil;
                                 minvalue=dats[0].m45floor;
                                 raterequ=json.M45;
                             }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                                 maxvalue=dats[0].d20ceil;
                                 minvalue=dats[0].d20floor;
                                 raterequ=json.D20;
                             }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                                 maxvalue=dats[0].d40ceil;
                                 minvalue=dats[0].d40floor;
                                 raterequ=json.D40;
                             }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                                 maxvalue=dats[0].d45ceil;
                                 minvalue=dats[0].d45floor;
                                 raterequ=json.D40;
                             }
                             
                             
                             
                            html=html+"<tr>"+
                             "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                             "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                             "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                             "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                             "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                             "<tr><td  > <b>POD </b>" +row.pod+ "</td></tr>";                          
                              
                             
                           //  rvalid = true;
                             msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                         }
                         }

                 }
             
         });
   
     
 });
       // Get a reference to the button element
const button = document.getElementById("savebutton");
 if(rvalid){
     ngDialog.openConfirm({            
         template:
             
' <div class="modal-header">CONFIRMATION</div> '+
             '  <div class="row"> '+
             '  <div class="col-lg-12"> '+
             '   <div class="col-lg-12"> '+
             '  OF Rate less than rate control rate.Do you want to Continue? '+
             '    </div> '+
             '   </div>  '+
             '  </div> '+
             '  <div class="modal-footer">'+

             '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
             '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
             '  </div>'
              ,
         plain: true,
         scope:$scope           
     }).then(function(value){
         rvalid = false;          


         var frmData = new FormData();
         frmData.append("file", $scope.excelfile);

         //  $scope.quotation.file= frmData ;

         $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
         console.log(quotation);

       

			button.disabled = true;
         $http.post('app/customerRateRequest/savCustomerRateRequest', $scope.quotation).success(function(data) {
             if (data.success == true) {
                
                  if ($scope.files.length > 0) {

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
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }else{
                     logger.logSuccess("Data Saved Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }
				button.disabled = false;
             } else {
				button.disabled = false;
                 logger.logError(data.message);
             }

         }).error(function(data) {
			button.disabled = false;
             logger.logError("Error Please Try Again");
         });
     
     },function(reject){
         console.log(reject);
         
         
     });
 
 }else{
     if (dohvalid || uqrvalid || bbovalid  || rvalid || mesvalid || sudvalid)  {
         logger.logError(msg)

     } else {

         var frmData = new FormData();
         frmData.append("file", $scope.excelfile);

         //  $scope.quotation.file= frmData ;

         $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
         console.log(quotation);


		// Disable the button
		button.disabled = true;
         $http.post('app/customerRateRequest/savCustomerRateRequest', $scope.quotation).success(function(data) {
             if (data.success == true) {
                 if ($scope.files.length > 0) {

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
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }else{
                     logger.logSuccess("Data Saved Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }
					button.disabled = false;
             } else {
					button.disabled = false;
                 logger.logError(data.message);
             }

         }).error(function(data) {
					button.disabled = false;
             logger.logError("Error Please Try Again");
         });
     }
 }

       

    }
    
    $scope.saveandAccept = function(transQuotForm) {

    	  var alertmsg=$scope.checkValidation1();
    	        
    	        if($scope.checkundefined(alertmsg)){
    	            $scope.saveAccept(transQuotForm);            
    	        }else{
    	            logger.logError(alertmsg);
    	        }
    	    };
    
    $scope.saveAccept = function() {
    	  var alertmsg=$scope.checkValidation1();
        var quotation = $scope.quotation;
        var s1 = "";
        var dohvalid=false,uqrvalid=false,bbovalid=false,mesvalid=false,sudvalid=false;
        $scope.validated = true;
        var invalid = false;
        var msg = "";
        $scope.quotation.modeofcrr='S';
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.pod ==row.pod && subrow.payer ==row.payer && subrow.service ==row.service ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        invalid=true;
                    }
                }
            });
            
        });
        if(invalid){
            logger.logError(msg);
            return false;
        }
        
        
        
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            row.updatedhistory='';
            
             debugger;
             
            if($scope.checkundefined(row.handson.length) || row.handson.length == 0 || row.handson[0].Type ==''||row.handson[0].Type ==null) {
				dohvalid = true;
				msg = "Please add charges or add NIL charges";
			}
            
            if(!dohvalid){
            
            angular.forEach(gtJSON, function(handson, handId) {
                if(handson.Type=='OF' && (handson.M20==undefined || handson.M20==null || handson.M20==0)
                        && (handson.M40==undefined || handson.M40==null || handson.M40==0)
                        && (handson.M45==undefined || handson.M45==null || handson.M45==0)
                        && (handson.D20==undefined || handson.D20==null || handson.D20==0)
                        && (handson.D40==undefined || handson.D40==null || handson.D40==0)
                        && (handson.D45==undefined || handson.D45==null || handson.D45==0)){
                    //dohvalid=true;
                    msg="Please add OF charges";
                    

                    
                    if(($scope.quotation.containerType=='BREAKBULK' || $scope.quotation.containerType=='LUMPSUM') && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')){
                        dohvalid = true;
                        msg = "Please add OF charges";
                    }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')) {
                        dohvalid = true;
                        msg = "Please add OF charges";
                    }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                        dohvalid = true;
                        msg = " NIL value not allow for OF charge";
                    }else if(handson.Type == 'OF' &&  $scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                        dohvalid = true;
                        msg = " NIL value not allow for OF charge";
                    }
                
                    
                }
        
            })
            
            }
            
//            try {
//               
//                var rawOld = sharedDataService.getOldMRGData();
//
//                // normalize oldHandson to an array of {Type, M20, M40,...}
//                var oldHandson = [];
//                if (!rawOld) {
//                    console.error("sharedDataService returned no old data");
//                } else if (Array.isArray(rawOld)) {
//                    // either rawOld is already the handson array or an array of objects containing handson
//                    if (rawOld.length && rawOld[0] && Array.isArray(rawOld[0].handson)) {
//                        oldHandson = rawOld[0].handson;
//                    } else {
//                        oldHandson = rawOld; // maybe it is already the handson array
//                    }
//                } else if (rawOld.handson && Array.isArray(rawOld.handson)) {
//                    oldHandson = rawOld.handson;
//                } else {
//                    // fallback: if rawOld has chargesDetails which contains handson objects
//                    console.warn("Unexpected oldMRGData shape:", rawOld);
//                }
//
//                // newHandson for THIS row (user edits)
//                var newHandson = row.handson;
//                if (!Array.isArray(newHandson) || newHandson.length === 0) {
//                    // nothing to compare for this row
//                    // continue to next 'row' in your outer loop
//                } else if (!Array.isArray(oldHandson) || oldHandson.length === 0) {
//                    console.error("Old handson missing or empty:", oldHandson);
//                    // treat as no comparison possible — skip or set invalid as per business rule
//                } else {
//                    // fields to compare (extend if you have more)
//                    var keys = ["M20","M40","M45","D20","D40","D45"];
//
//                    // We'll trigger exactly ONE popup if ANY old-Type is matched and ALL numeric fields in that type have new>old.
//                    var popupShown = false;
//
//                    // Loop only old-defined types, as you required
//                    for (var i = 0; i < oldHandson.length && !popupShown; i++) {
//                        var oldRow = oldHandson[i];
//                        if (!oldRow || !oldRow.Type) continue; // skip empty
//
//                        // Find matching type in newHandson (manual loop instead of .find for compatibility)
//                        var newRow = null;
//                        for (var j = 0; j < newHandson.length; j++) {
//                            if (newHandson[j] && newHandson[j].Type === oldRow.Type) {
//                                newRow = newHandson[j];
//                                break;
//                            }
//                        }
//
//                        if (!newRow) {
//                            // user didn't enter this type — per your rule, skip (or treat as fail if you want)
//                            continue;
//                        }
//
//                        // Now check ALL numeric keys: require every newVal > oldVal
//                        var allGreater = true;
//                        for (var k = 0; k < keys.length; k++) {
//                            var key = keys[k];
//                            // only compare numeric-like fields; treat undefined/null as 0
//                            var oldVal = Number(oldRow[key] || 0);
//                            var newVal = Number(newRow[key] || 0);
//
//                            if (!(newVal > oldVal)) {
//                                allGreater = false;
//                                break;
//                            }
//                        }
//
//                        
//                        if (allGreater) {
//                            popupShown = true;
//                            invalid = true; // prevent the normal save
//
//                            // Instead of logger, show a confirm popup
//                            var msg = "You entered charges greater than the previous MRG charges.\n\n" +
//                                      "Click OK to generate the Quotation Automatically";
//
//                            if (confirm(msg)) {
//                            	$scope.autoapprovel = true;
//                            	
//                            	
//
//                            } else {
//                                // USER CLICKED NO → JUST STOPl
//                                logger.logError("Operation canceled by user.");
//                            }
//
//                            break; // stop processing more types
//                        }
//
//                    }
//
//                    // if we didn't show popup, we can optionally log that no full-increase was found
//                    if (!popupShown) {
//                         console.log("No type had all new values > old values");
//                    }
//                }
//            } catch (e) {
//                console.error("Comparison failed:", e);
//            }


            try {
                var rawOld = sharedDataService.getOldMRGData();
                var oldHandson = [];
                
                if (!rawOld) {
                    console.error("sharedDataService returned no old data");
                } else if (Array.isArray(rawOld)) {
                    if (rawOld.length && rawOld[0] && Array.isArray(rawOld[0].handson)) {
                        oldHandson = rawOld[0].handson;
                    } else {
                        oldHandson = rawOld;
                    }
                } else if (rawOld.handson && Array.isArray(rawOld.handson)) {
                    oldHandson = rawOld.handson;
                } else {
                    console.warn("Unexpected oldMRGData shape:", rawOld);
                }

                var newHandson = row.handson;
                if (!Array.isArray(newHandson) || newHandson.length === 0) {
                    // Skip if no new data
                    return;
                }
                
                if (!Array.isArray(oldHandson) || oldHandson.length === 0) {
                    console.error("Old handson missing or empty:", oldHandson);
                    return;
                }

                var keys = ["M20", "M40", "M45", "D20", "D40", "D45"];
                var popupShown = false;
                
                // Track conditions
                var allOldTypesExistInNew = true;
                var allMatchingTypesAllValuesGreater = true;
                var anyMatchingTypeHasSmallerValue = false;
                var missingOldTypes = [];

                console.log("Old Handson:", oldHandson);
                console.log("New Handson:", newHandson);

                // Check if ALL old types exist in new data
                for (var i = 0; i < oldHandson.length; i++) {
                    var oldRow = oldHandson[i];
                    if (!oldRow || !oldRow.Type) continue;

                    // Find matching type in newHandson
                    var newRow = null;
                    for (var j = 0; j < newHandson.length; j++) {
                        if (newHandson[j] && newHandson[j].Type === oldRow.Type) {
                            newRow = newHandson[j];
                            break;
                        }
                    }

                    if (!newRow) {
                        // Old type doesn't exist in new data - VIOLATION
                        allOldTypesExistInNew = false;
                        missingOldTypes.push(oldRow.Type);
                        console.log("❌ Old type missing in new data:", oldRow.Type);
                    }
                }

                // Only proceed with value comparison if ALL old types exist in new data
                if (allOldTypesExistInNew) {
                    console.log("✅ All old types exist in new data - proceeding with value comparison");
                    
                    // Now compare values for all matching types
                    for (var i = 0; i < oldHandson.length; i++) {
                        var oldRow = oldHandson[i];
                        if (!oldRow || !oldRow.Type) continue;

                        // Find matching type in newHandson (guaranteed to exist now)
                        var newRow = null;
                        for (var j = 0; j < newHandson.length; j++) {
                            if (newHandson[j] && newHandson[j].Type === oldRow.Type) {
                                newRow = newHandson[j];
                                break;
                            }
                        }

                        console.log("Comparing type:", oldRow.Type, "Old:", oldRow, "New:", newRow);

                        // Check ALL values for this matching type
                        for (var k = 0; k < keys.length; k++) {
                            var key = keys[k];
                            var oldVal = Number(oldRow[key] || 0);
                            var newVal = Number(newRow[key] || 0);

                            console.log(`  ${key}: Old=${oldVal}, New=${newVal}, Greater=${newVal > oldVal}`);

                            if (newVal < oldVal) {
                                // ANY value is smaller in matching type
                                anyMatchingTypeHasSmallerValue = true;
                                allMatchingTypesAllValuesGreater = false;
                                console.log(`  ❌ ${key} is smaller - blocking`);
                                break;
                            } else if (newVal === oldVal) {
                                // Values are equal - not greater
                                allMatchingTypesAllValuesGreater = false;
                                console.log(`  ⚠️ ${key} is equal - not all greater`);
                            }
                            // If newVal > oldVal, continue checking (this is good)
                        }
                        
                        // If we found any smaller value, break early
                        if (anyMatchingTypeHasSmallerValue) {
                            break;
                        }
                    }
                }

                console.log("Final Results:", {
                    allOldTypesExistInNew: allOldTypesExistInNew,
                    allMatchingTypesAllValuesGreater: allMatchingTypesAllValuesGreater,
                    anyMatchingTypeHasSmallerValue: anyMatchingTypeHasSmallerValue,
                    missingOldTypes: missingOldTypes
                });

                // Logic for handling the results
                if (!allOldTypesExistInNew) {
                    // BLOCK: User removed old charge types
                    logger.logError("Cannot proceed: The following charge types from previous MRG are missing: " + missingOldTypes.join(", "));
                    invalid = true;
                } 
                else if (anyMatchingTypeHasSmallerValue) {
                    // BLOCK: Any matching type has ANY value smaller than previous
                    logger.logError("You entered charges are smaller than previous MRG charges, so I am unable to create a quotation.");
                    invalid = true;
                } 
                else if (allMatchingTypesAllValuesGreater && !popupShown) {
                    // POPUP: ALL old types exist AND ALL values in ALL types are greater than previous
                    popupShown = true;
                    
                    var msg = "You entered charges greater than the previous MRG charges for all types.\n\n" +
                              "Click OK to generate the Quotation Automatically";

                    if (confirm(msg)) {
                        $scope.autoapprovel = true;
                        // Allow continuation - DON'T set invalid = true
                        console.log("User confirmed - allowing continuation with autoapprove");
                    } else {
                        logger.logError("Operation canceled by user.");
                        invalid = true;
                    }
                }
                else {
                    // Mixed scenario: All old types exist, but some values are equal (not all greater)
                    logger.logError("All charge types must have values greater than previous MRG values to proceed.");
                    invalid = true;
                }

            } catch (e) {
                console.error("Comparison failed:", e);
                invalid = true;
            }

            // SFS RATE (F3895): refuse anything filed below the customer's floor.
            try {
                var sfsMessages = $scope.checkSfsFloor(index, gtJSON);
                if (sfsMessages.length > 0) {
                    logger.logError("Below the SFS rate filed for this customer: " + sfsMessages.join(" "));
                    invalid = true;
                }
            } catch (e) {
                // A failure in the check itself must not block the save.
                console.error("SFS floor check failed:", e);
            }


            if (row.pol == 'QADOH' || row.pod == 'QADOH'){
                dohvalid=true;
                msg="Please add THC charges"
            }
            if (row.pol == 'SOBBO' || row.pod == 'SOBBO'){
                bbovalid=true;
                msg="Please add THC charges"
            }
            if(row.pol == 'UQR' || row.pod == 'UQR' ){
                uqrvalid = true; 
                msg="Please add THC charges"
            }
            if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
           
            if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                dohvalid = true;
                msg = "Please add THC charges"
            }    
            if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                mesvalid = true;
                msg = "Please add THC charges"
            }    
            if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                sudvalid = true;
                msg = "Please add THC charges"
            }    

            
            if (row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO' || row.pol == 'CNSHA' || row.pod == 'CNSHA' || row.pol == 'CNNGB' || row.pod == 'CNNGB' || row.pol == 'QAMES' || row.pod == 'QAMES' || row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                
                
                if(row.pol == 'QADOH' || row.pod == 'QADOH' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT DOHA' ){                            
                            dohvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT DOHA' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            dohvalid = true;                       
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SOBBO' || row.pod == 'SOBBO' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='BERBERRA THC' ){ 
                            bbovalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='BERBERRA THC' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            bbovalid = true;                       
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT UMMQASR' ){                           
                            uqrvalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT UMMQASR' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            uqrvalid = true;                       
                            msg = "Please add charges for  THC AT UMMQASR Surcharge";
                        }
                        
                    });
                }
                
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    debugger;
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT SHANGHAI Surcharge";
                        }

                    });
                }
                
                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    debugger;
                    angular.forEach(gtJSON, function(json, jsindex) {
                    if (json.Type != null && json.Type.trim() == 'THC AT NINGBO') {
                    dohvalid = false;

                    }

                    if (json.Type != null && json.Type.trim() == 'THC AT NINGBO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                    dohvalid = true;
                    msg = "Please add charges for THC AT NINGBO Surcharge";
                    }

                    });
                    }
                
                if(row.pol == 'QAMES' || row.pod == 'QAMES' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT MESAIEED' ){                            
                            mesvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT MESAIEED' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            mesvalid = true;                       
                            msg = "Please add charges for  THC AT MESAIEED Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SDPZU' || row.pod == 'SDPZU' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT PORT SUDAN' ){                            
                            sudvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT PORT SUDAN' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            sudvalid = true;                       
                            msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                        }
                        
                    });
                }

            }
        });
        var rvalid=false;
        var html="";
 angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
     
     var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
     var gtJSON = JSON.parse(gtdata);
     $scope.obj={
             mlo:$scope.quotation.mloCode,
             pol:row.pol,
             pod:row.pod
     }
     row.autoapprove='N'
     row.status="WAITING";
             angular.forEach(gtJSON, function(json, maidx) {
                 
                 if(json.Type!=null && json.Type=='OF'){
                     
                     var mloCategory = $filter('filter')($scope.mloList, {
                         id : $scope.quotation.mloCode
                     });
                     var company='C0001';
                     if(row.service  !='' && row.service!=undefined && row.service !=null  ){
                         var checkdta = $filter('filter')($scope.sectorList, {
                             id : row.service
                         },true);
                         if(checkdta !=undefined && checkdta.length !=0){
                             company=checkdta[0].baseCompany
                         }
                     }
                    
                     
                     
                     var dats =  [];
                     
                     if(company=='C0003' && $scope.userDetails.userId!='E640' && $scope.userDetails.userId!='E1447' && 
                             $scope.userDetails.userId!='E557' && $scope.userDetails.userId!='E461' && $scope.userDetails.userId!='E792'
                                 && $scope.userDetails.userId!='E276'){
                         dats = $filter('filter')($scope.ratecontrolList, {
                            pol:row.pol,pod:row.pod
                         });
                     }
                     if(dats !=undefined && dats.length !=0){
                         var date = row.subValidfroms.split("/");
                         var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                         date = row.subValidTos.split("/");
                         var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                         
                         var date = dats[0].fromdate.split("/");
                         var fromdate = new Date(date[2], date[1] - 1, date[0]);
                         date =dats[0].todate.split("/");
                         var todate = new Date(date[2], date[1] - 1, date[0]);
                         
                         
                         
                         
                     }
                     if(dats ==undefined || dats.length ==0){                        
                         row.status="WAITING";
                         row.autoapprove='N'
                     }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                         row.status="WAITING";
                         row.autoapprove='N'
                     }else{
                         
                         if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                 && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                 (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                 &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                                && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                        &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                          )  {
                             row.status="ACCEPTED"
                                 row.autoapprove='Y'
                         }else{
                           //  rvalid=true;
                         }
                         if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                                 dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                                 
                         || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                         dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                             var maxvalue=0;
                             var minvalue=0;
                             var raterequ=0;
                             if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                                 maxvalue=dats[0].m20ceil;
                                 minvalue=dats[0].m20floor;
                                 raterequ=json.M20;
                             }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                                 maxvalue=dats[0].m40ceil;
                                 minvalue=dats[0].m40floor;
                                 raterequ=json.M40;
                             }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                                 maxvalue=dats[0].m45ceil;
                                 minvalue=dats[0].m45floor;
                                 raterequ=json.M45;
                             }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                                 maxvalue=dats[0].d20ceil;
                                 minvalue=dats[0].d20floor;
                                 raterequ=json.D20;
                             }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                                 maxvalue=dats[0].d40ceil;
                                 minvalue=dats[0].d40floor;
                                 raterequ=json.D40;
                             }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                                 maxvalue=dats[0].d45ceil;
                                 minvalue=dats[0].d45floor;
                                 raterequ=json.D40;
                             }
                             
                             
                             
                            html=html+"<tr>"+
                             "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                             "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                             "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                             "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                             "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                             "<tr><td  > <b>POD </b>" +row.pod+ "</td></tr>";                          
                              
                             
                           //  rvalid = true;
                             msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                         }
                         }

                 }
             
         });
   
     
 });
       // Get a reference to the button element
const button = document.getElementById("savebutton");
 if(rvalid){
     ngDialog.openConfirm({            
         template:
             
' <div class="modal-header">CONFIRMATION</div> '+
             '  <div class="row"> '+
             '  <div class="col-lg-12"> '+
             '   <div class="col-lg-12"> '+
             '  OF Rate less than rate control rate.Do you want to Continue? '+
             '    </div> '+
             '   </div>  '+
             '  </div> '+
             '  <div class="modal-footer">'+

             '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
             '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
             '  </div>'
              ,
         plain: true,
         scope:$scope           
     }).then(function(value){
         rvalid = false;          


         var frmData = new FormData();
         frmData.append("file", $scope.excelfile);

         //  $scope.quotation.file= frmData ;

         $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
         console.log(quotation);

       

			button.disabled = true;
         $http.post('app/customerRateRequest/savCustomerRateRequest', $scope.quotation).success(function(data) {
             if (data.success == true) {
                
                  if ($scope.files.length > 0) {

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
                     if($scope.autoapprovel)
                	 {
                    	 $scope.id = data.lQuotationBean[0].quotationNo;
                	 $scope.submitAccept($scope.quotation);
                	 }
                     logger.logSuccess("Data Saved Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }else{
                	 if($scope.autoapprovel)
                	 {
                		 $scope.id = data.lQuotationBean[0].quotationNo;
                	 $scope.submitAccept($scope.quotation);
                	 }
                     logger.logSuccess("Data Saved Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }
				button.disabled = false;
             } else {
				button.disabled = false;
                 logger.logError(data.message);
             }

         }).error(function(data) {
			button.disabled = false;
             logger.logError("Error Please Try Again");
         });
     
     },function(reject){
         console.log(reject);
         
         
     });
 
 }else{
     if (dohvalid || uqrvalid || bbovalid  || rvalid || mesvalid || sudvalid)  {
         logger.logError(msg)

     } else {

         var frmData = new FormData();
         frmData.append("file", $scope.excelfile);

         //  $scope.quotation.file= frmData ;

         $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
         console.log(quotation);


		// Disable the button
		button.disabled = true;
         $http.post('app/customerRateRequest/savCustomerRateRequest', $scope.quotation).success(function(data) {
             if (data.success == true) {
                 if ($scope.files.length > 0) {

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
                     if($scope.autoapprovel)
                    	 {
                    	 $scope.id = data.lQuotationBean[0].quotationNo;
                    	 $scope.submitAccept($scope.quotation);
                    	 }
                     logger.logSuccess("Data Saved Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }else{
                	 
                	 if($scope.autoapprovel)
                	 {
                		 $scope.id = data.lQuotationBean[0].quotationNo;
                	 $scope.submitAccept($scope.quotation);
                	 }
                	 
                     logger.logSuccess("Data Saved Successfully");
                     $location.path('/customerRateRequest/view/' + data.lQuotationBean[0].quotationNo);
                   
                 }
					button.disabled = false;
             } else {
					button.disabled = false;
                 logger.logError(data.message);
             }

         }).error(function(data) {
					button.disabled = false;
             logger.logError("Error Please Try Again");
         });
     }
 }

       

    }

    
    function hideActivePapers(index, handsontable, data, container,approved) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL" ],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50,100 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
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
                        //if($scope.companydetails.text !='C0003' && $scope.companydetails.text !='C0017'){
                          //  $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');
                        //}
                       

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                       // if($scope.companydetails.text !='C0003' && $scope.companydetails.text !='C0017'){
                        //$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');
                        //}

                    }

                }

            } ,cells : function(r, c, prop) {
                var cellProperties = {};
               
                if(approved!='' && approved !=null && approved!=undefined && approved!='null'){
                    cellProperties.readOnly = true;
                }
                return cellProperties;
            }

        });

    }
    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
});



app.controller('customerQuotationAddCtrl', function($scope,validationService , $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {

    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.ratecontrolList = [];   
    var url = 'app/ratecontrol/validlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
    $http.get(url).success(function(data) {
        if (data.success == true) {
            $scope.ratecontrolList= data.lRateControlBean;
        } else {
            logger.logError("Error Please Try Again");
        }
    
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $scope.copyQuot = function(index, row) {
        var idx = index - 1;
  

        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }
    
    $scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.quotation.mloCode='';
            $('#mlo_id .selectivityId').click();
        }
        else if(obj=='VESSEL'){
            $scope.quotation.vessel='';
            $('#vessel_id .selectivityId').click();
        }
        else if(obj=='QUOTTYPE'){
            $scope.quotation.quotationType='';
            $('#quotationType_id .selectivityId').click();
        }   else if(obj=='VOYAGE'){
            $scope.quotation.voyage='';
            $('#voyage_id .selectivityId').click();
        }

       
    }

    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");

        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $("#handsonprevdiv" + index).css("display", "block");

            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
            $("#handsonprevdiv" + index).css("display", "none");

        }

    }
    
    $scope.termsofshipmentList = [];
    $scope.quotationTypeList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];

    $scope.getQuotationType = function() { 
        $http.get('app/customerRateRequest/quotType').success(function(data) {

        $scope.quotationTypeList = data.commonUtilityBean;

    }).error(function(data) {

    });}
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
        data["id"] = "TK/CY";
        data["text"] = "TK/CY";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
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

    $scope.quotation = {
        vessel : '',
        quotationType : '',
        voyage : '',
        mloCode : '',
        mlo : '',
        payerList:[],
        charges : [],
        tendershare:0,
        teus:0,
        projVolume:0,
        containerType:'',
    }
    $scope.disabled=false;
    $scope.editdata = function() {
        $scope.mloMaster = [];

        $scope.getQuotationType();
        $scope.getTermsOfShipment();

        $scope.id = $stateParams.quotationNo;
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;

            $http.get('app/TransQuot/getVessel').success(function(datas) {
                $scope.vesselList = datas;
                $scope.defaultvesselList = angular.copy($scope.vesselList);

                $http.get('app/Quotation/getPayementCenter').success(function(datas) {
                    $scope.paymentcenter = datas.lQuotationBean;

                    $http.get('app/customerRateRequest/getSector').success(function(datas) {
                        $scope.sectorList = datas.commonUtilityBean;
                       

                        $http.post('app/customerRateRequest/getQuotationDetails', $scope.id).success(function(datas) {
                            $scope.quotations = datas.lQuotationBean[0];
                            
                            $scope.quotation = {
                                vessel : '',
                                quotationType : '',
                                voyage : '',
                                mloCode : '',
                                payerList:[],
                                tendershare:0,
                                teus:0,
                                projVolume:0,
                                containerType:'',
                                modeofcrr:'',
                                charges : [ {
                                    chargesDetails : [ {
                                        termsofshipment : 'FIFO',
                                        portList : [],
                                        payerList : [],
                                        payment : '',
                                        service : '',
                                        pol : '',
                                        pod : '',
                                        payer : '',
                                        subValidfroms : '',
                                        subValidTos : '',
                                        slotloss : 0.0,
                                        qty1:0,
                                        qty2:0,
                                        qty3:0,
                                        rate1:0,
                                        rate2:0,
                                        rate3:0,
                                        trans:false
                                    } ]
                                } ]
                            }

                            $scope.quotation.mloName = $scope.quotations.mloName;
                            $scope.quotation.dataOfIssues = $scope.quotations.dataOfIssue;
                            $scope.quotation.paymentTerms = $scope.quotations.paymentTerms;
                            $scope.quotation.quotationType = $scope.quotations.quotationType;
                            $scope.quotation.mloCode = $scope.quotations.mloCode;
                            $scope.quotation.vessel = $scope.quotations.vessel;
                            $scope.quotation.payerList = $scope.quotations.payerList;
                            $scope.quotation.approveby=$scope.quotations.approveby;
                            $scope.quotation.tendershare=$scope.quotations.tendershare;
                            $scope.quotation.teus=$scope.quotations.teus;
                            $scope.quotation.projVolume=$scope.quotation.projVolume;
                            $scope.quotation.containerType=$scope.quotations.containerType
                            $scope.quotation.containerTypeBilling=$scope.quotations.containerTypeBilling
                            $scope.quotation.woNo=$scope.quotations.woNo;
                            if($scope.quotation.approveby!='' && $scope.quotation.approveby !=null && $scope.quotation.approveby!=undefined && $scope.quotation.approveby!='null'){
                                $scope.disabled=true;
                            }
                           
                            $scope.quotation.charges = [ {
                                chargesDetails : []
                            } ];
                            if ($scope.quotations.vessel != null && $scope.quotations.vessel != undefined && $scope.quotations.vessel != '') {
                                $http.get('app/commonUtility/voyageList?vesselCode='+$scope.quotations.vessel).success(function(datas) {
                                    $scope.voyageList = datas;
                                    $scope.voyage = $scope.quotations.voyage;
                                    var obj = $filter('filter')($scope.voyageList, {
                                        id : $scope.quotations.voyage
                                    },true);
                                    $scope.quotation.voyage = $scope.quotations.voyage;
                                }).error(function(data) {

                                });
                            }
                            angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {
                                if(chargesDetail.reqStatus =='ACCEPTED' && $scope.checkundefined(chargesDetail.createNewQuot)){
                                    
                               
                                var table = {
                                    select : '',
                                    service : chargesDetail.sectorCode,
                                    pol : chargesDetail.pol,
                                    pod : chargesDetail.pod,
                                    payer : chargesDetail.payerCode,
                                    subValidfroms : chargesDetail.validFrom,
                                    subValidTos : chargesDetail.validTill,
                                    handson : chargesDetail.handson,
                                    remarks : chargesDetail.remarks,
                                    payment : chargesDetail.payment,
                                    termsofshipment : chargesDetail.termsofshipment,
                                    portList : chargesDetail.portList,
                                    payerList : chargesDetail.payerList,
                                    slotloss : chargesDetail.slotloss,
                                    disabled:false,
                                    updatedhistory:chargesDetail.updatedhistory,
                                    phcpayer:chargesDetail.phcpayer,
                                    thcqahmdpayer:chargesDetail.thcqahmdpayer,
                                    thcjeapayer:chargesDetail.thcjeapayer,
                                    thcuqrpayer:chargesDetail.thcuqrpayer,
                                    ipapayer:chargesDetail.ipapayer,
                                    qty1:chargesDetail.qty1,
                                    qty2:chargesDetail.qty2,
                                    qty3:chargesDetail.qty3,
                                    rate1:chargesDetail.rate1,
                                    rate2:chargesDetail.rate2,
                                    rate3:chargesDetail.rate3,
                                    trans:chargesDetail.trans,
                                    pricingremarks:chargesDetail.pricingremarks
                                }
                                chargesDetail.approveby='Y'
                                if(chargesDetail.approveby!='' && chargesDetail.approveby !=null && chargesDetail.approveby!=undefined && chargesDetail.approveby!='null'){
                                    table.disabled=true;
                                }
                                console.log(chargesDetail.payerList);
                                var size = [];
                                $scope.quotation.charges[0].chargesDetails.push(table);
                                }

                            });
                            $http.get('app/Quotation/handsonData').success(function(datas) {
                                if (datas.success == true) {
                                    var data = datas.ldata;
                                    $scope.surcharge = data[0].surchargeDefault;
                                    $scope.surchargesData = data[0].surchargeDefault;
                                    $scope.defaultdata = angular.copy($scope.surchargesData);
                                    $scope.container = data[0].container;
                                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                                    var index=0;
                                    angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, chargesDetailindex) {
                                        if(chargesDetail.reqStatus =='ACCEPTED' && $scope.checkundefined(chargesDetail.createNewQuot)){
                                       
                                        $scope.quotation.voyage = $scope.quotations.voyage;
                                        
                                        //hideActivePapers(index, 'handson', $scope.surchargesData, $scope.container);
                                        hideActivePapers(index, 'handson', chargesDetail.handson, $scope.container,chargesDetail.approveby);
                                        $('#subValidToDate' + index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                            minDate: "01/01/2015"
                                        })
                                        $("#subValidToDate" + index).on("dp.change", function(e) {
                                            var from = $("#subValidfrom" + index).val();
                                            var date = from.split("/");
                                            from = new Date(date[2], date[1] - 1, date[0]);
                                            var to = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid To greater then  Valid From");
                                                $("#subValidTo" + index).val('');
                                            }
                                          
                                            
                                            $scope.quotation.charges[0].chargesDetails[index].subValidTos=$("#subValidTo" + index).val();
                                        });
                                        $('#subValidfromDate' + index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime : false,
                                            minDate: "01/01/2015"
                                        })
                                        $("#subValidfromDate" + index).on("dp.change", function(e) {
                                            var to = $("#subValidTo" + index).val();
                                            var date = to.split("/");
                                            to = new Date(date[2], date[1] - 1, date[0]);

                                            var from = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid From less then  Valid To");
                                                $("#subValidfrom" + index).val('');

                                            }
                                            $scope.quotation.charges[0].chargesDetails[index].subValidfroms=$("#subValidfrom" + index).val();
                                             
                                        });
                                        index++;
                                    }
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
        }).error(function(data) {

        });
        }).error(function(data) {

        });
    }
    
    
    $scope.mloList = [];
    $scope.$watch('quotation.mloCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if ($scope.mloList.length > 0) {
                var obj = $filter('filter')($scope.mloList, {
                    id : newValue
                },true);
                if(obj!=undefined && obj.length>0)
                $scope.quotation.paymentTerms = obj[0].paymentTerms;
            }
            $scope.payerPorts = {
                    mloCode : newValue,
                    pol : '',
                    pod : ''
                }
           
                $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {

                    $scope.quotation.payerList = payerPortsdata.lQuotationBean;

                }).error(function(data) {

                });
            $http.post('app/customerRateRequest/getPhcPort', newValue).success(function(payerPortsdata) {

                $scope.payerList = payerPortsdata.lQuotationBean;

            }).error(function(data) {

            });
             angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                $scope.payerPorts = {
                    mloCode : newValue,
                    pol : row.pol,
                    pod : row.pod
                }
                handpervQuot(index, $scope.payerPorts);
           });

        } else {
            if ($scope.quotation.charges.length == 1) {
                angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                    $scope.quotation.charges[0].chargesDetails[index].payerList = [];
                    $scope.quotation.charges[0].chargesDetails[index].payer = '';
                });
            }

        }

    });
    
    function handpervQuot(index, payerPorts) {
        $http.post('app/customerRateRequest/getPerviousCustomerRateReq', payerPorts).success(function(payerPortsdata) {

            var $container = $("#handsonPrev" + index);
            var type = "";
            if (payerPortsdata.ldata.length > 0) {
                type = payerPortsdata.ldata[0].QUOT
            }
            $container.handsontable({
                data : payerPortsdata.ldata,
                colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
                columns : [ {

                    "data" : "Type",
                    readOnly : true
                }, {
                    "data" : "M20",
                    readOnly : true
                }, {
                    "data" : "M40",
                    readOnly : true
                }, {
                    "data" : "M45",
                    readOnly : true
                }, {
                    "data" : "D20",
                    readOnly : true
                }, {
                    "data" : "D40",
                    readOnly : true
                }, {
                    "data" : "D45",
                    readOnly : true
                } ],
            });

        }).error(function(data) {

        });
    }

    $scope.dropdownValue = function() {
        $scope.edit = false;

        $scope.quotation = {
            vessel : '',
            quotationType : '',
            voyage : '',
            mloCode : '',
            payerList:[],
            tendershare:0,
            teus:0,
            projVolume:0,
            containerType:'',
            modeofcrr:'',
            charges : [ {
                chargesDetails : [ {
                    termsofshipment : 'FIFO',
                    portList : [],
                    payerList : [],
                    payment : '',
                    service : '',
                    pol : '',
                    pod : '',
                    payer : '',
                    subValidfroms : '',
                    subValidTos : '',
                    slotloss : 0.0,
                    qty1:0,
                    qty2:0,
                    qty3:0,
                    rate1:0,
                    rate2:0,
                    rate3:0,
                    trans:false
                } ]
            } ]
        }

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

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/customerRateRequest/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
          

        }).error(function(data) {

        });
        $http.get('app/Quotation/getPayementCenter').success(function(datas) {
            $scope.paymentcenter = datas.lQuotationBean;
        }).error(function(data) {

        });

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

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[0].portList = datas.lQuotationBean;

                }).error(function(data) {

                });

                hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container,'');
                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('')
                    }
                    $scope.quotation.charges[0].chargesDetails[0].subValidTos=$("#subValidTo0").val();
                });
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('')
                    }
                    
                    $scope.quotation.charges[0].chargesDetails[0].subValidfroms=$("#subValidfrom0").val();
                    

                });

            }
        }).error(function(data) {

        });

    }
    $scope.submitupdate = function(transQuotForm) {

        if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.update(transQuotForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.update = function() {
        var quotation = $scope.quotation;
        var s1 = "";

        var mlo = $scope.quotation.mloCode;
        $scope.validated = true;
        var invalid=false;
        var msg='';
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.pod ==row.pod && subrow.payer ==row.payer && subrow.service ==row.service ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        invalid=true;
                    }
                }
            });
            
        });
        if(invalid){
            logger.logError(msg);
            return false;
        }
        var dohvalid=false,uqrvalid=false,bbovalid=false,mesvalid=false,sudvalid=false;
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            
            row.updatedhistory=row.updatedhistory;
            if(!row.disabled){
                
                angular.forEach(gtJSON, function(handson, handId) {
                    if(handson.Type=='OF' && (handson.M20==undefined || handson.M20==null || handson.M20==0)
                            && (handson.M40==undefined || handson.M40==null || handson.M40==0)
                            && (handson.M45==undefined || handson.M45==null || handson.M45==0)
                            && (handson.D20==undefined || handson.D20==null || handson.D20==0)
                            && (handson.D40==undefined || handson.D40==null || handson.D40==0)
                            && (handson.D45==undefined || handson.D45==null || handson.D45==0)){
                        dohvalid=true;
                        msg="Please add OF charges";
                    }
                    
                })
                
                if (row.pol == 'QADOH' || row.pod == 'QADOH'){
                    dohvalid=true;
                    msg="Please add THC charges"
                }
                if (row.pol == 'SOBBO' || row.pod == 'SOBBO'){
                    bbovalid=true;
                    msg="Please add THC charges"
                }
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    uqrvalid = true; 
                    msg="Please add THC charges"
                }
                
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }
               
                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }    
               
                if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                    mesvalid = true;
                    msg = "Please add THC charges"
                }    
               
                if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                    sudvalid = true;
                    msg = "Please add THC charges"
                }    

            if (row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO' || row.pol == 'CNSHA' || row.pod == 'CNSHA' || row.pol == 'CNNGB' || row.pod == 'CNNGB' || row.pol == 'QAMES' || row.pod == 'QAMES' || row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                
                
                if(row.pol == 'QADOH' || row.pod == 'QADOH' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT DOHA' ){                            
                            dohvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT DOHA' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            dohvalid = true;                       
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SOBBO' || row.pod == 'SOBBO' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='BERBERRA THC' ){ 
                            bbovalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='BERBERRA THC' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            bbovalid = true;                       
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT UMMQASR' ){                           
                            uqrvalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT UMMQASR' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            uqrvalid = true;                       
                            msg = "Please add charges for  THC AT UMMQASR Surcharge";
                        }
                        
                    });
                }
                

                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                                   debugger;
                                   angular.forEach(gtJSON, function(json, jsindex) {
                                       if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI') {
                                           dohvalid = false;

                                       }

                                       if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                           dohvalid = true;
                                           msg = "Please add charges for THC AT SHANGHAI Surcharge";
                                       }

                                   });
                               }

                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                                   debugger;
                                   angular.forEach(gtJSON, function(json, jsindex) {
                                       if (json.Type != null && json.Type.trim() == 'THC AT NINGBO') {
                                           dohvalid = false;

                                       }

                                       if (json.Type != null && json.Type.trim() == 'THC AT NINGBO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                           dohvalid = true;
                                           msg = "Please add charges for THC AT NINGBO Surcharge";
                                       }

                                   });
                               }    
                
                if(row.pol == 'QAMES' || row.pod == 'QAMES' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT MESAIEED' ){                            
                            mesvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT MESAIEED' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            mesvalid = true;                       
                            msg = "Please add charges for  THC AT MESAIEED Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SDPZU' || row.pod == 'SDPZU' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT PORT SUDAN' ){                            
                            sudvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT PORT SUDAN' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            sudvalid = true;                       
                            msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                        }
                        
                    });
                }
            }
        }
        });
        var rvalid=true;
 angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
     
     var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
     var gtJSON = JSON.parse(gtdata);
     $scope.obj={
             mlo:$scope.quotation.mloCode,
             pol:row.pol,
             pod:row.pod
     }
    
             angular.forEach(gtJSON, function(json, maidx) {
                 
                 if(json.Type!=null && json.Type=='OF'){
                     
                     var mloCategory = $filter('filter')($scope.mloList, {
                         id : $scope.quotation.mloCode
                     });
                     var dats = $filter('filter')($scope.ratecontrolList, {
                         category :mloCategory[0].mloCategory,pol:row.pol,pod:row.pod
                     },true);
                     if(dats ==undefined || dats.length ==0){
                      //   msg ="Row "+(index+1)+": Rate Control is not available port pair. ";
                     //    rvalid = true;
                     }else{
                         if ((dats[0].m20floor<json.M20   || dats.m40floor<json.M40    ||
                                 dats.m45floor<json.M45   || dats.d20floor<json.D20  || dats.d40floor<json.D40   ||    dats.d45floor<json.D45)  ){

                       //  rvalid = true;
                       //  msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                     }else{
                         rvalid=false;
                     }
                     }

                 }
             
         });
   
     
 });
        if (bbovalid || uqrvalid || dohvalid || mesvalid || sudvalid) {
            logger.logError(msg);
        }else{
            $scope.quotation.mlo = '';

            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            $scope.quotation.quotationNo = $scope.id
       		$('#updatebutton').attr('disabled', true);
            $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                if (data.success == true) {
                    logger.logSuccess("Data Updated Successfully");
                    $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                } else {
       				$('#updatebutton').attr('disabled', false);
                    logger.logError(data.message);
                }
       			$('#updatebutton').attr('disabled', false);
            }).error(function(data) {
       			$('#updatebutton').attr('disabled', false);
                logger.logError("Error Please Try Again");
            });  
        }
       
    }
    $scope.functiondata = function() {
        $scope.id = $stateParams.quotationNo;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editdata();
            $scope.edit = true;
        } else {
            $scope.edit = false;
            $scope.dropdownValue();
        }
    }
    $scope.functiondata();
    $scope.addRow = function(tables) {

        var chargedata = {
            termsofshipment : 'FIFO',
            portList : [],
            payerList : [],
            payment : '',
            service : '',
            pol : '',
            pod : '',
            payer : '',
            subValidfroms : '',
            subValidTos : '',
            slotloss : 0.0,
            qty1:0,
            qty2:0,
            qty3:0,
            rate1:0,
            rate2:0,
            rate3:0,
            trans:false
        }
        tables.chargesDetails.push(chargedata);
        var len = tables.chargesDetails.length;
        var ln = len - 1;
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[ln].portList = datas.lQuotationBean;
                }).error(function(data) {

                });

                hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container,'');
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidToDate" + ln).on("dp.change", function(e) {
                    var from = $("#subValidfrom" + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo" + ln).val('')
                    }
                    $scope.quotation.charges[0].chargesDetails[ln].subValidTos=$("#subValidTo" + ln).val();
                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidfromDate" + ln).on("dp.change", function(e) {
                    var to = $("#subValidTo" + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom" + ln).val('')
                    }
                    $scope.quotation.charges[0].chargesDetails[ln].subValidfroms=$("#subValidfrom" + ln).val();
                     
                });
            }
        }).error(function(data) {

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

    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    $scope.checkValidation=function(){
        
        var alertmsg="<ui><h4>Please fill the required fields</h4>";
        var msg="";
        if($scope.checkundefined($scope.quotation.mloCode)){
            msg=msg+"<li>CUSTOMER :Field is required.</li>";
        } if($scope.checkundefined($scope.quotation.quotationType)){
            msg=msg+"<li>QUOTATION TYPE :Field is required.</li>";
        }
        
        if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.vessel)){
            msg=msg+"<li>VESSEL :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.voyage)){
            msg=msg+"<li>VOYAGE :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.teus)){
            msg=msg+"<li>TEUS :Field is required.</li>";
        }if(!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.projVolume)){
            msg=msg+"<li>Projected Volume :Field is required.</li>";
        }
       
      
        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {            
            chargesDetail.subValidfroms=$("#subValidfrom" + index).val();
            chargesDetail.subValidTos=$("#subValidTo" + index).val();
            if($scope.checkundefined(chargesDetail.termsofshipment)){
                msg=msg+"<li>Row :"+(index+1)+"# TERMS OF SHIPMENT :Field is required.</li>";
            }
            if($scope.checkundefined(chargesDetail.service)){
                msg=msg+"<li>Row :"+(index+1)+"# SERVICE :Field is required.</li>";
            }
            
            if($scope.checkundefined(chargesDetail.pol)){
                msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
            }
            if($scope.checkundefined(chargesDetail.pod)){
                msg=msg+"<li>Row :"+(index+1)+"# POD :Field is required.</li>";
            }
            if($scope.checkundefined(chargesDetail.payer)){
                msg=msg+"<li>Row :"+(index+1)+"# PAYER :Field is required.</li>";
            }
//            if (chargesDetail.termsofshipment =='FIFO' && chargesDetail.pol=='PSA' && $scope.companydetails.text != 'C0001' 
//                && $scope.checkundefined(chargesDetail.phcpayer)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# PHC PAYER :Field is required.</li>";
//            }
           
            if($scope.checkundefined(chargesDetail.subValidfroms)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM :Field is required.</li>";
            }
            if($scope.companydetails.text !='C0001' && $scope.checkundefined(chargesDetail.subValidTos)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL :Field is required.</li>";
            }           
            var polva = $filter('filter')(chargesDetail.portList, {
                id : chargesDetail.pol
            },true);
            
            var podva = $filter('filter')(chargesDetail.portList, {
                id : chargesDetail.pod
            },true);
            
            if($scope.checkundefined(polva) || polva.length<=0){
                msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
            }
            if($scope.checkundefined(podva) || podva.length<=0){
                msg=msg+"<li>Row :"+(index+1)+"# POD :Field is required.</li>";
            }
            
        });
        alertmsg=alertmsg+msg+"</ui>";
        if($scope.checkundefined(msg)){
            return '';
        }else 
         {
            return  alertmsg;
        }
        
      
        
    }
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
        
    }).error(function(datas) {
    });
    
    $scope.submit = function(transQuotForm) {

        
var alertmsg=$scope.checkValidation();
        
        if($scope.checkundefined(alertmsg)){
            $scope.save(transQuotForm);            
        }else{
            logger.logError(alertmsg);
        }
      /*  if (new validationService().checkFormValidity($scope.quotationForm)) {
            $scope.save(transQuotForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
        }*/
    };
    $scope.cancel = function() {
        $location.path("/customerRateRequest/list");

    };
    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $scope.save = function() {
        var quotation = $scope.quotation;
        var s1 = "";
        var dohvalid=false,uqrvalid=false,bbovalid=false;
        $scope.validated = true;
        var invalid = false;
        var msg = "";
        
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.pod ==row.pod && subrow.payer ==row.payer && subrow.service ==row.service ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        invalid=true;
                    }
                }
            });
            
        });
        if(invalid){
            logger.logError(msg);
            return false;
        }
        
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            row.updatedhistory='';
            
            angular.forEach(gtJSON, function(handson, handId) {
                if(handson.Type=='OF' && (handson.M20==undefined || handson.M20==null || handson.M20==0)
                        && (handson.M40==undefined || handson.M40==null || handson.M40==0)
                        && (handson.M45==undefined || handson.M45==null || handson.M45==0)
                        && (handson.D20==undefined || handson.D20==null || handson.D20==0)
                        && (handson.D40==undefined || handson.D40==null || handson.D40==0)
                        && (handson.D45==undefined || handson.D45==null || handson.D45==0)){
                    dohvalid=true;
                    msg="Please add OF charges";
                }
                
            })
          
            if (row.pol == 'QADOH' || row.pod == 'QADOH'){
                dohvalid=true;
                msg="Please add THC  charges"
            }
            if (row.pol == 'SOBBO' || row.pod == 'SOBBO'){
                bbovalid=true;
                msg="Please add  THC charges"
            }
            if(row.pol == 'UQR' || row.pod == 'UQR' ){
                uqrvalid = true; 
                msg="Please add THC  charges"
            }
            if (row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                
                
                if(row.pol == 'QADOH' || row.pod == 'QADOH' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT DOHA' ){                            
                            dohvalid = false;
                            
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT DOHA' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            dohvalid = true;                       
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'SOBBO' || row.pod == 'SOBBO' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='BERBERRA THC' ){ 
                            bbovalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='BERBERRA THC' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            bbovalid = true;                       
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }
                        
                    });
                }
                
                if(row.pol == 'UQR' || row.pod == 'UQR' ){
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null    && json.Type.trim() =='THC AT UMMQASR' ){                           
                            uqrvalid = false;
                        }
                        
                        
                        if (json.Type != null && json.Type.trim() =='THC AT UMMQASR' && 
                                json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues==undefined || json.nilvalues ==null || json.nilvalues=="" || json.nilvalues=='null')) {
                            uqrvalid = true;                       
                            msg = "Please add charges for  THC AT UMMQASR Surcharge";
                        }
                        
                    });
                }
                
                
            }
        });
        var rvalid=true
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            $scope.obj={
                    mlo:$scope.quotation.mloCode,
                    pol:row.pol,
                    pod:row.pod
            }
           
                    angular.forEach(gtJSON, function(json, maidx) {
                        
                        if(json.Type!=null && json.Type=='OF'){
                            
                            var mloCategory = $filter('filter')($scope.mloList, {
                                id : $scope.quotation.mloCode
                            },true);
                            var dats = $filter('filter')($scope.ratecontrolList, {
                                category :mloCategory[0].mloCategory,pol:row.pol,pod:row.pod
                            });
                            if(dats ==undefined || dats.length ==0){
                              //  msg ="Row "+(index+1)+": Rate Control is not available Port pair. ";
                              //  rvalid = true;
                            }else{
                                if ((dats[0].m20floor<json.M20   || dats.m40floor<json.M40    ||
                                        dats.m45floor<json.M45   || dats.d20floor<json.D20  || dats.d40floor<json.D40   ||    dats.d45floor<json.D45)  ){

                              //  rvalid = true;
                              //  msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                            }else{
                                rvalid=false;
                            }
                            }

                        }
                    
                });
          
            
        });
        if (dohvalid || uqrvalid || bbovalid )  {
            logger.logError(msg)

        } else {

            var frmData = new FormData();
            frmData.append("file", $scope.excelfile);
 

            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);

            
            $scope.quotation.oldQuotationNo = $scope.id
            $http.post('app/Quotation/saveQuotation', $scope.quotation).success(function(data) {
                if (data.success == true) {
                    $scope.quotation.quotationNo=data.lQuotationBean[0].quotationNo;
                    $http.post('app/customerRateRequest/insertQuotation', $scope.quotation).success(function(datas) {
                        if (datas.success == true) {
                           
                            logger.logSuccess("Data Saved Successfully");
                            
                            //$location.path('/customerRateRequest/list');
                            $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                         }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                
                    
                    
                 
                } else {
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }

    }

  
    function hideActivePapers(index, handsontable, data, container,approved) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL" ],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50,100 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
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
               
                if(approved!='' && approved !=null && approved!=undefined && approved!='null'){
                    cellProperties.readOnly = true;
                }
                return cellProperties;
            }

        });

    }
    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
});

app.controller('customerratereqtableCtrl', function($scope, $http, $filter, ngDialog, logger,$stateParams,sharedDataService,sfsRateService) {
	
	
	// --- START OF NEW CODE ---
	$scope.isOneOff = false;

	$scope.checkQuotationType = function () {
	    $scope.isOneOff = ($scope.quotation.quotationType === 'ONEOFF');
	};

	// --- REPLACE YOUR EXISTING fetchVoyagePorts WITH THIS ---
	$scope.fetchVoyagePorts = function(voyageNo) {
	    $http.post('booking/request/pod', voyageNo).success(function(data) {
	        var voyagePorts = [];
	        
	        angular.forEach(data, function(item, index) {
	            var portCodeRaw = item.portCode || "";
	            var parts = portCodeRaw.split('-');
	            
	            // Extract sequence and port name (e.g., "1-NSICT" -> seq: 1, name: "NSICT")
	            var seq = parts.length > 1 ? parseInt(parts[0], 10) : index;
	            var portName = parts.length > 1 ? parts.slice(1).join('-') : portCodeRaw;

	            // Push ALL ports (Do not remove duplicates)
	            voyagePorts.push({
	                id: portName,
	                text: portName,
	                seq: seq,
	                originalCode: portCodeRaw
	            });
	        });
	        
	        // Sort by sequence to ensure proper geographical order
	        voyagePorts.sort(function(a, b) { return a.seq - b.seq; });

	        $scope.row.masterPortList = voyagePorts;
	        $scope.row.polportList = voyagePorts;
	        filterPodList();
	    }).error(function(data) {
	        logger.logError("Error fetching voyage ports");
	    });
	};
	// --------------------------------------------------------

	// Watch for Voyage changes (For ONEOFF)
	$scope.$watch('quotation.voyage', function(newVoyage, oldVoyage) {
	    $scope.checkQuotationType();
	    if ($scope.isOneOff && newVoyage) {
	        $scope.fetchVoyagePorts(newVoyage);
	    }
	});

	// Watch for Quotation Type changes
	$scope.$watch('quotation.quotationType', function(newType, oldType) {
	    $scope.checkQuotationType();
	    if ($scope.isOneOff && $scope.quotation.voyage) {
	        $scope.fetchVoyagePorts($scope.quotation.voyage);
	    }
	});


	$scope.$watch('row.service', function(newValue, oldValue) {
        $scope.row.portList = [];
        // --- ADDED THIS CHECK ---
        $scope.checkQuotationType();
        if ($scope.isOneOff && $scope.quotation.voyage) {
            return; // Let the voyage watcher handle port loading for ONEOFF
        }
        // ------------------------

        if (newValue != '' && newValue != undefined) {
            $http.post('app/Quotation/getServicePort', newValue).success(function(data) {
                $scope.row.masterPortList = data; // CHANGED to masterPortList
                filterPodList();                  // ADDED filter call
            }).error(function(data) {});
            
            $http.post('app/customerRateRequest/getServicePort', newValue).success(function(datasagent) {
                $scope.row.polportList = datasagent;
            }).error(function(datasagent) {});
            
        } else {
            $http.get('app/Quotation/getPort').success(function(datas) {
                $scope.row.masterPortList = datas.lQuotationBean; // CHANGED to masterPortList
                filterPodList();                                  // ADDED filter call
            }).error(function(data) {});
           
            $http.get('app/customerRateRequest/polport').success(function(datas) {
                $scope.row.polportList = datas.commonUtilityBean;
            }).error(function(data) {});
        }
    });

    // ==========================================
    // 2. POL WATCH (Preserved Old Logic + ONEOFF Sequence)
    // ==========================================
    $scope.$watch('row.pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            // A. Apply ONEOFF Sequence Filtering
            filterPodList();

            // B. Clear POD if POL was changed manually
            if (newValue !== oldValue) {
                $scope.row.pod = '';
            }

            var pod = $scope.row.pod;
            if (pod != null && pod != '' && pod != undefined) {
                // C. Old Logic: Prevent same POL and POD
                if (pod == newValue) {
                    $scope.row.pol = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                
                // D. Old Logic: Update Handsontable Headers
                var colHeaderList = $("#handson" + $scope.trIndex).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + pod + ")";
                    $("#handson" + $scope.trIndex).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }

                // E. Old Logic: Fetch Previous Quotation
                $scope.payerPorts = {
                    mloCode : $scope.quotation.mloCode,
                    pol : newValue,
                    pod : pod,
                    quotationNo: $stateParams.quotationNo
                };
                handpervQuot($scope.trIndex, $scope.payerPorts);
            }
            
            // F. Old Logic: Fetch Payer List based on POL
            var payerPortsForPayer = {
                mloCode : $scope.quotation.mloCode,
                pol : newValue,
                pod : ''
            };
            $http.post('app/Quotation/getPayerFromPort', payerPortsForPayer).success(function(payerPortsdata) {
                $scope.row.payerList = payerPortsdata.lQuotationBean;
            }).error(function(data) {});
        }
    });

    // ==========================================
    // 3. POD WATCH (Preserved Old Logic)
    // ==========================================
    $scope.$watch('row.pod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var pol = $scope.row.pol;
            if (pol != null && pol != '' && pol != undefined) {
                
                // A. Old Logic: Prevent same POL and POD
                if (pol == newValue) {
                    $scope.row.pod = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                
                // B. Old Logic: Update Handsontable Headers
                var colHeaderList = $("#handson" + $scope.trIndex).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + newValue + ")";
                    $("#handson" + $scope.trIndex).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }

                // C. Old Logic: Fetch Previous Quotation
                $scope.payerPorts = {
                    mloCode : $scope.quotation.mloCode,
                    pol : pol,
                    pod : newValue,
                    quotationNo: $stateParams.quotationNo
                };
                handpervQuot($scope.trIndex, $scope.payerPorts);
            }
        }
    });

    // ==========================================
    // 4. PAYER WATCH (Preserved Old Logic)
    // ==========================================
    $scope.$watch('row.payer', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var obj = $filter('filter')($scope.quotation.payerList, { id : newValue });
            if (obj != undefined && obj.length > 0) {
                $scope.row.payment = obj[0].payment;
            }
        }
    });

 // --- REPLACE YOUR EXISTING filterPodList WITH THIS ---
    function filterPodList() {
        $scope.checkQuotationType();
        
        if (!$scope.row.masterPortList || $scope.row.masterPortList.length === 0) return;
        
        if (!$scope.row.pol) {
            $scope.row.portList = $scope.row.masterPortList;
            return;
        }

        if ($scope.isOneOff) {
            // ONEOFF: POD must be strictly AFTER the FIRST occurrence of POL in the sequence
            var polIndex = -1;
            for (var i = 0; i < $scope.row.masterPortList.length; i++) {
                if ($scope.row.masterPortList[i].id === $scope.row.pol) {
                    polIndex = i;
                    break; // Stop at the first match
                }
            }
            
            if (polIndex !== -1) {
                // Slice the array to ONLY include ports that come AFTER the POL
                $scope.row.portList = $scope.row.masterPortList.slice(polIndex + 1);
            } else {
                $scope.row.portList = [];
            }
        } else {
            // NORMAL (NON-ONEOFF): No restriction, load fully
            $scope.row.portList = $scope.row.masterPortList;
        }
    }
// -----------------------------------------------------

    // ==========================================
    // 6. PREVIOUS QUOTATION FUNCTION (Preserved Old Logic)
    // ==========================================
    function handpervQuot(index, payerPorts) {
        $http.post('app/customerRateRequest/getPerviousCustomerRateReq', payerPorts).success(function(payerPortsdata) {
            var $container = $("#handsonPrev" + index);
            var type = "";
            if (payerPortsdata.ldata.length > 0) {
                type = payerPortsdata.ldata[0].QUOT
            }
            $container.handsontable({
                data : payerPortsdata.ldata,
                colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
                columns : [ 
                    { "data" : "Type", readOnly : true }, 
                    { "data" : "M20", readOnly : true }, 
                    { "data" : "M40", readOnly : true }, 
                    { "data" : "M45", readOnly : true }, 
                    { "data" : "D20", readOnly : true }, 
                    { "data" : "D40", readOnly : true }, 
                    { "data" : "D45", readOnly : true } 
                ],
            });
        }).error(function(data) {});
    }


	$scope.$watchCollection(function() {
	    return [
	        $scope.row.pol,
	        $scope.row.pod,
	        $scope.row.subValidfroms,
	        $scope.row.subValidTos
	    ];
	}, function(newValues, oldValues) {
	    if (angular.equals(newValues, oldValues)) return;

	    var [newPol, newPod, newValidFrom, newValidTo] = newValues;
	    var rowIndex = $scope.trIndex;

	    if (newPol && newPod && newValidFrom && newValidTo) {
	        console.log('✅ All 4 fields selected. Triggering functions...');
	        console.log('POL:', newPol, '| POD:', newPod, '| Valid From:', newValidFrom, '| Valid To:', newValidTo);
	        // Call editdataMRG, which will then handle initializing/updating the Handsontable
	        $scope.editdataMRG(newPol, newPod, newValidFrom, newValidTo, rowIndex);
	        $scope.editdataSFS(newPol, newPod, newValidFrom, newValidTo, rowIndex);


	    } else {
	        console.log('⏸ Waiting for all 4 fields to be filled before calling backend.');
	    }
	});

	/*
	 * SFS RATE (F3895) -- the customer's filed minimum rates for this lane.
	 * Read-only companion to the MRG grid; the CustAdd controller blocks a save
	 * that falls below it.
	 */

	/**
	 * The customer is held on the parent CRR scope. editdataMRG() shadows
	 * $scope.quotation on this row's child scope with an MRG-shaped object that
	 * carries no customer, so walk up until a scope actually has one.
	 */
	$scope.resolveCrrCustomer = function() {
	    var scope = $scope;
	    while (scope) {
	        if (scope.quotation && scope.quotation.mloCode) {
	            return scope.quotation.mloCode;
	        }
	        scope = scope.$parent;
	    }
	    return null;
	};

	// The customer can be picked after the lane, so re-run the SFS lookup on its
	// own when it changes. MRG is customer-independent and stays untouched.
	$scope.$watch(function() {
	    return $scope.resolveCrrCustomer();
	}, function(newCustomer, oldCustomer) {
	    if (newCustomer === oldCustomer || !$scope.row) {
	        return;
	    }
	    if ($scope.row.pol && $scope.row.pod && $scope.row.subValidfroms && $scope.row.subValidTos) {
	        $scope.editdataSFS($scope.row.pol, $scope.row.pod, $scope.row.subValidfroms,
	                $scope.row.subValidTos, $scope.trIndex);
	    }
	});

	// Sector is part of the match, so re-run when the line's sector changes.
	$scope.$watch(function() {
	    return $scope.row ? $scope.row.service : null;
	}, function(newSector, oldSector) {
	    if (newSector === oldSector || !$scope.row) {
	        return;
	    }
	    if ($scope.row.pol && $scope.row.pod && $scope.row.subValidfroms && $scope.row.subValidTos) {
	        $scope.editdataSFS($scope.row.pol, $scope.row.pod, $scope.row.subValidfroms,
	                $scope.row.subValidTos, $scope.trIndex);
	    }
	});

	$scope.editdataSFS = function(newPol, newPod, newValidFrom, newValidTo, rowIndex) {
	    var mloCode = $scope.resolveCrrCustomer();

	    sharedDataService.setSfsRateData(rowIndex, null);
	    try { $("#handsonSFS" + rowIndex).empty(); } catch (e) { /* grid not rendered yet */ }

	    // row.service is the CRR line's sector; blank falls back to a catch-all sheet
	    var lookup = sfsRateService.fetchFloor(mloCode, newPol, newPod, newValidFrom, newValidTo,
	            $scope.row ? $scope.row.service : null);
	    if (!lookup) {
	        // No customer picked yet -- nothing to look up.
	        return;
	    }

	    lookup.then(function(floor) {
	        // Customers without a filed SFS rate are the normal case -- stay quiet.
	        if (!floor) {
	            return;
	        }
	        sharedDataService.setSfsRateData(rowIndex, floor);
	        handSfs(rowIndex, floor.handson, floor.sfsNo);
	    });
	};

	function handSfs(index, data, sfsNo) {
	    $("#handsonSFS" + index)
	        .html('<div class="mrg-header"><strong>SFS Rate: ' + sfsNo + '</strong></div><div class="table-wrapper"></div>');

	    $("#handsonSFS" + index + " .table-wrapper").handsontable({
	        data : data,
	        fillHandle : false,
	        minSpareRows : 0,
	        contextMenu : false,
	        manualColumnResize : false,
	        manualRowResize : false,
	        readOnly : true,
	        disableVisualSelection : true,
	        colHeaders : [ "SFS RATE - TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" ],
	        colWidths : [ 200, 50, 50, 50, 50, 50, 50, 100 ],
	        columns : [ {
	            "data" : "Type"
	        }, {
	            "data" : "M20",
	            "format" : "0.000",
	            "type" : "numeric"
	        }, {
	            "data" : "M40",
	            "format" : "0.000",
	            "type" : "numeric"
	        }, {
	            "data" : "M45",
	            "format" : "0.000",
	            "type" : "numeric"
	        }, {
	            "data" : "D20",
	            "format" : "0.000",
	            "type" : "numeric"
	        }, {
	            "data" : "D40",
	            "format" : "0.000",
	            "type" : "numeric"
	        }, {
	            "data" : "D45",
	            "format" : "0.000",
	            "type" : "numeric"
	        }, {
	            "data" : "nilvalues"
	        } ],
	        autoWrapRow : true
	    });
	}

	 $scope.doubleshowTable = function(index, row) {

	        var n = $("#handsondiv" + index).css("display");

	        if (n == 'none') {
	            $("#handsondiv" + index).css("display", "block");
	            $("#handsonprevdiv" + index).css("display", "block");
	            $("#handsonMRGdiv" + index).css("display", "block");
	            $("#handsonSFSdiv" + index).css("display", "block");

	            $scope.addindex = index;
	        } else if (n == 'block') {

	            $("#handsondiv" + index).css("display", "none");
	            $("#handsonprevdiv" + index).css("display", "none");
	            $("#handsonMRGdiv" + index).css("display", "none");
	            $("#handsonSFSdiv" + index).css("display", "none");

	        }
	 }
	
	  $scope.doubleshowTableEdit = function(index, row) {

	        var n = $("#handsondiv" + index).css("display");

	        if (n == 'none') {
	            $("#handsondiv" + index).css("display", "block");
	            $("#handsonprevdiv" + index).css("display", "block");
	            $("#handsonMRGdiv" + index).css("display", "block");

	            $scope.addindex = index;
	        } else if (n == 'block') {

	            $("#handsondiv" + index).css("display", "none");
	            $("#handsonprevdiv" + index).css("display", "none");
	            $("#handsonMRGdiv" + index).css("display", "none");

	        }
	        var rowIndex = $scope.trIndex;
	        $scope.editdataMRG($scope.row.pol, $scope.row.pod, $scope.row.subValidfroms, $scope.row.subValidTos,rowIndex);

	     
	 }
	  
	  $scope.AddPayer = function(index, row) {
	        $scope.selectedRow = angular.copy(row);  // avoid modifying main table directly
//	        ngDialog.open({
//	            template: 'ADD_PAYER',
//	            scope: $scope
//	        });
	        ngDialog.open({
	            template: 'ADD_PAYER',
	            scope: $scope,
	            className: 'ngdialog-theme-default',
	            overlay: true,
	            data: {},
	            preCloseCallback: function() {},
	            plain: false,
	            showClose: true,
	            name: 'ADD_PAYER_DIALOG'
	        });
	    };
	    
	    
	    $scope.savePayer = function(selectedRow) {
	    	var mlocode = $scope.$parent.quotation.mloCode;
	    	
	    	$scope.payerPorts.mloCode = mlocode;
	    	console.log(mlocode);
	    	
	    	console.log("Clicked");
	           $http.post('app/ratecontrol/savePayerDetail?mlocode=' + mlocode,selectedRow).success(function(result) {
	             
	               if(result){
	                   $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {
	                    		$scope.quotation.payerList = payerPortsdata.lQuotationBean;
	                            console.log($scope.quotation.payerList);
	                            }).error(function(data) {

	                   });
	                  
	                  
	                   logger.logSuccess("Payer added successfully");
	                   ngDialog.close({
	                       template: 'ADD_PAYER',
	                       scope: $scope
	                   });     
	               }else{
	                   $scope.isShow = true; 
	                   logger.logError("Payer not added");
	                   return false;
	               }
	           }); 
	  };

	  $scope.refresh = function () {
		  
	        $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {
	            $scope.quotation.payerList = [];
	            	 $scope.quotation.payerList = payerPortsdata.lQuotationBean;
	                    console.log($scope.quotation.payerList);

	           }).error(function(data) {

	           });
	  }
	
	   $scope.doubleshowTable1 = function(index, row) {

	        var n = $("#handsondiv" + index).css("display");
	        
	        var n = $("#handsonMRGdiv" + index).css("display");

	        

	        if (n == 'none') {
	            $("#handsondiv" + index).css("display", "block");
	            $("#handsonMRGdiv" + index).css("display", "block");
	            $("#handsonSFSdiv" + index).css("display", "block");

	            $scope.addindex = index;
	        }

	    }
	   
	// --- safer reset: don't assume $scope.quotation exists
	   $scope.resetMRGData = function () {
	       var oldPayerList = ($scope.quotation && $scope.quotation.payerList) || [];
	       $scope.quotations = null;
	       $scope.MRG_number = null;
	       $scope.container = [];
	       $scope.chargesDetail = {};
	       $scope.quotation = {
	           payerList: oldPayerList,
	           charges: [{
	               chargesDetails: []
	           }]
	       };
	   };

	   $scope.oldMRGData = [];

	   $scope.editdataMRG = function(newPol, newPod, newValidFrom, newValidTo, rowIndex) {
	       $scope.mloMaster = [];

	       // keep one initial reset to clear UI state but preserve any existing payerList
	       $scope.resetMRGData();

	       $scope.container = [];
	       $scope.MRG_number = '';

	       $scope.getQuotationType();
	       $scope.getTermsOfShipment();

	       $scope.id = $stateParams.quotationNo;

	       var payload = { newPol: newPol, newPod: newPod, newValidFrom: newValidFrom, newValidTo: newValidTo };

	       $http.post('app/qTariff/editCRRMRGDetails', payload).success(function(datas) {

	           // DO NOT call resetMRGData() here — it wipes what we need
	           $scope.oldMRGData = [];
	           $scope.container = [];

	           if (!datas || !datas.lQuotationBean || datas.lQuotationBean.length === 0) {
	               // only reset here because there's no data to show
	               $scope.resetMRGData();
	               $scope.oldMRGData = [];
	               $scope.container = [];
	               $scope.MRG_number = null;

	               try { $("#handsonMRG" + rowIndex).empty(); } catch (e) { /* ignore if not present */ }

	               logger.logError("No MRG Charges Available for the Particular POL,POD,Valid From and Valid Till");
	               return;
	           }

	           // use returned quotation
	           $scope.quotations = datas.lQuotationBean[0];
	           $scope.MRG_number = $scope.quotations.quotationNo;

	           // Build quotation ONCE and include payerList from backend if present,
	           // otherwise fall back to whatever resetMRGData preserved.
	           var backendPayerList = $scope.quotations.payerList || ($scope.quotation && $scope.quotation.payerList) || [];

	           $scope.quotation = {
	               vessel: $scope.quotations.vessel || '',
	               quotationType: $scope.quotations.quotationType || '',
	               voyage: $scope.quotations.voyage || '',
	               mloCode: $scope.quotations.mloCode || '',
	               payerList: angular.copy(backendPayerList), // <- critical: restore backend list
	               custEmailId: $scope.quotations.custEmailId || '',
	               tendershare: $scope.quotations.tendershare || 0,
	               teus: $scope.quotations.teus || 0,
	               projVolume: $scope.quotations.projVolume || 0,
	               containerType: $scope.quotations.containerType || '',
	               modeofcrr: $scope.quotations.modeofcrr || '',
	               charges: [{ chargesDetails: [] }]
	           };

	           // copy other fields explicitly (safer than later overwrites)
	           $scope.quotation.mloName = $scope.quotations.mloName;
	           $scope.quotation.dataOfIssues = $scope.quotations.dataOfIssue;
	           $scope.quotation.paymentTerms = $scope.quotations.paymentTerms;
	           $scope.quotation.currencyCode = $scope.quotations.currencyCode;
	           $scope.quotation.approveby = $scope.quotations.approveby;
	           $scope.quotation.subslot = $scope.quotations.subslot;
	           $scope.quotation.containerTypeBilling = $scope.quotations.containerTypeBilling;
	           $scope.quotation.files = $scope.quotations.files;
	           $scope.quotation.woNo = $scope.quotations.woNo;
	           $scope.quotation.customerapprovedate = $scope.quotations.customerapprovedate;

	           // Fill charges details into the safe structure we created
	           angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

	               var table = {
	                   select: '',
	                   service: chargesDetail.sectorCode,
	                   pol: chargesDetail.pol,
	                   pod: chargesDetail.pod,
	                   payer: chargesDetail.payerCode,
	                   subValidfroms: chargesDetail.validFrom,
	                   subValidTos: chargesDetail.validTill,
	                   handson: chargesDetail.handson,
	                   remarks: chargesDetail.remarks,
	                   payment: chargesDetail.payment,
	                   termsofshipment: chargesDetail.termsofshipment,
	                   portList: chargesDetail.portList || [],
	                   // payerList: chargesDetail.payerList || [], // only if you need per-row payer lists
	                   slotloss: chargesDetail.slotloss,
	                   disabled: false,
	                   reqStatus: chargesDetail.reqStatus,
	                   phcpayer: chargesDetail.phcpayer,
	                   thcqahmdpayer: chargesDetail.thcqahmdpayer,
	                   thcjeapayer: chargesDetail.thcjeapayer,
	                   thcuqrpayer: chargesDetail.thcuqrpayer,
	                   ipapayer: chargesDetail.ipapayer,
	                   qty1: chargesDetail.qty1,
	                   qty2: chargesDetail.qty2,
	                   qty3: chargesDetail.qty3,
	                   rate1: chargesDetail.rate1,
	                   rate2: chargesDetail.rate2,
	                   rate3: chargesDetail.rate3,
	                   trans: chargesDetail.trans,
	                   pricingremarks: chargesDetail.pricingremarks
	               };

	               if (chargesDetail.reqStatus != 'WAITING') {
	                   table.disabled = true;
	               }

	               $scope.quotation.charges[0].chargesDetails.push(table);
	           });

	           // load handson data
	           $http.get('app/Quotation/handsonData').success(function(datas) {
	               if (datas.success === true) {
	                   var data = datas.ldata;
	                   $scope.surcharge = data[0].surchargeDefault;
	                   $scope.surchargesData = data[0].surchargeDefault;
	                   $scope.defaultdata = angular.copy($scope.surchargesData);
	                   $scope.container = data[0].container;
	                   $scope.getSurchargeNOTDefault = data[0].surcharge;

	                   angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {
	                       $scope.quotation.charges[0].chargesDetails[index].payer = $scope.quotations.charges[0].chargesDetails[index].payerCode;
	                       $scope.quotation.voyage = $scope.quotations.voyage;

	                       if (Array.isArray(chargesDetail.handson) && chargesDetail.handson.length > 0 && $scope.MRG_number) {
	                           handMrg(rowIndex, 'handson', chargesDetail.handson, $scope.container, chargesDetail.approveby, $scope.MRG_number);
	                       } else {
	                           logger.logError("No MRG Charges Available for the Particular POL,POD,Valid From and Valid Till");
	                       }

	                       // datetimepickers
	                       $('#subValidToDate' + index).datetimepicker({
	                           format: 'DD/MM/YYYY',
	                           pickTime: false,
	                           minDate: "01/01/2015"
	                       }).on("dp.change", function(e) {
	                           var from = $("#subValidfrom" + index).val();
	                           if (from) {
	                               var date = from.split("/");
	                               var fromDate = new Date(date[2], date[1] - 1, date[0]);
	                               var to = e.date._d;
	                               if (to < fromDate) {
	                                   logger.logError("Please Select Valid To greater then  Valid From");
	                                   $("#subValidTo" + index).val('');
	                               } else {
	                                   $scope.quotation.charges[0].chargesDetails[index].subValidTos = $("#subValidTo" + index).val();
	                                   $scope.$applyAsync();
	                               }
	                           }
	                       });

	                       $('#subValidfromDate' + index).datetimepicker({
	                           format: 'DD/MM/YYYY',
	                           pickTime: false,
	                           minDate: "01/01/2015"
	                       }).on("dp.change", function(e) {
	                           var to = $("#subValidTo" + index).val();
	                           if (to) {
	                               var date = to.split("/");
	                               var toDate = new Date(date[2], date[1] - 1, date[0]);
	                               var from = e.date._d;
	                               if (toDate < from) {
	                                   logger.logError("Please Select Valid From less then  Valid To");
	                                   $("#subValidfrom" + index).val('');
	                               } else {
	                                   $scope.quotation.charges[0].chargesDetails[index].subValidfroms = $("#subValidfrom" + index).val();
	                                   $scope.$applyAsync();
	                               }
	                           }
	                       });
	                   });

	                   // store old MRG data once everything is ready
	                   setTimeout(function() {
	                       sharedDataService.setOldMRGData(angular.copy($scope.quotations.charges[0].chargesDetails));
	                       console.log("OLD MRG DATA FIXED:", $scope.oldMRGData);
	                   }, 300);
	               }
	           }).error(function(data) {
	               // handle handsonData error if needed
	           });

	       }).error(function(data) {
	           // handle editCRRMRGDetails error if needed
	       });
	   };

	   

//	   $scope.resetMRGData = function () {
//		   var oldPayerList = $scope.quotation.payerList || [];
//		    $scope.quotations = null;
//		    $scope.MRG_number = null;
//		    $scope.container = [];
//		    $scope.chargesDetail = {};
//		    // initialize quotation to a safe shape that UI code expects
//		    $scope.quotation = {
//		    		 payerList: oldPayerList,
//		        charges: [{
//		            chargesDetails: []   // empty but present
//		        }]
//		    };
//		};
//
//	   
//	   $scope.oldMRGData =[];
//	   $scope.editdataMRG = function(newPol,newPod,newValidFrom,newValidTo,rowIndex) {
//	        $scope.mloMaster = [];
//	        
//	        $scope.resetMRGData();
//	       
//	        $scope.container = [];
//	        $scope.MRG_number = '';
//	        
//
//	        $scope.getQuotationType();
//	        $scope.getTermsOfShipment();
//
//	        $scope.id = $stateParams.quotationNo;
//	        $http.post('app/qTariff/editCRRMRGDetails',{ newPol: newPol, newPod: newPod, newValidFrom: newValidFrom, newValidTo: newValidTo}).success(function(datas) {
//          	  $scope.resetMRGData();
//          	   // $scope.quotation = {};
//          	    $scope.oldMRGData = [];
//          	    $scope.container = [];
//          	    
//          	    if (!datas || !datas.lQuotationBean || datas.lQuotationBean.length === 0) {
//          	    	$scope.resetMRGData();
//          	        $scope.quotation = {};
//          	        $scope.oldMRGData = [];
//          	        $scope.container = [];
//          	        $scope.MRG_number = null;
//
//          	        // 2) Remove any rendered Handsontable HTML for this row (remove old table DOM)
//          	        // rowIndex is the index you pass to editdataMRG => use it here
//          	        try {
//          	            $("#handsonMRG" + rowIndex).empty();
//          	        } catch (e) { /* ignore if not present */ }
//
//          	        // 3) Ensure we do not proceed further
//          	        logger.logError("No MRG Charges Available for the Particular POL,POD,Valid From and Valid Till");
//          	        return;
//          	    }
//
//          	
//              $scope.quotations = datas.lQuotationBean[0];
//              $scope.MRG_number=datas.lQuotationBean[0].quotationNo;
//           // ✔️ ADD THIS BACK
//              $scope.quotation.payerList = angular.copy($scope.quotations.payerList);
//
//              $scope.quotation = {
//                  vessel : '',
//                  quotationType : '',
//                  voyage : '',
//                  mloCode : '',
//                  payerList : angular.copy($scope.quotations.payerList),
//                  custEmailId:'',
//                  tendershare:0,
//                  teus:0,
//                  projVolume:0,
//                  containerType:'',
//                  modeofcrr:'',
//                  charges : [ {
//                      chargesDetails : [ {
//                          termsofshipment : 'FIFO',
//                          portList : [],
//                          payerList : [],
//                          payment : '',
//                          service : '',
//                          pol : '',
//                          pod : '',
//                          payer : '',
//                          subValidfroms : '',
//                          subValidTos : '',
//                          slotloss : 0.0,
//                          reqStatus:'',
//                          phcpayer:'',
//                          thcqahmdpayer:'',
//                          thcjeapayer:'',
//                          thcuqrpayer:'',
//                          ipapayer:'',
//                          qty1:0,
//                          qty2:0,
//                          qty3:0,
//                          rate1:0,
//                          rate2:0,
//                          rate3:0,
//                          trans:false
//                      } ]
//                  } ]
//              }
//
//              $scope.quotation.mloName = $scope.quotations.mloName;
//              $scope.quotation.dataOfIssues = $scope.quotations.dataOfIssue;
//              $scope.quotation.paymentTerms = $scope.quotations.paymentTerms;
//              $scope.quotation.currencyCode = $scope.quotations.currencyCode;
//              $scope.quotation.quotationType = $scope.quotations.quotationType;
//              $scope.quotation.mloCode = $scope.quotations.mloCode;
//              $scope.quotation.vessel = $scope.quotations.vessel;
//             // $scope.quotation.payerList = $scope.quotations.payerList;
//              $scope.quotation.approveby=$scope.quotations.approveby;
//              $scope.quotation.custEmailId=$scope.quotations.custEmailId;
//              $scope.quotation.tendershare=$scope.quotations.tendershare;
//              $scope.quotation.teus=$scope.quotations.teus;
//              $scope.quotation.projVolume=$scope.quotations.projVolume;
//              $scope.quotation.subslot = $scope.quotations.subslot;
//              $scope.quotation.containerType=$scope.quotations.containerType;
//              $scope.quotation.containerTypeBilling=$scope.quotations.containerTypeBilling;
//              $scope.quotation.files=$scope.quotations.files;
//              $scope.quotation.woNo=$scope.quotations.woNo;
//              $scope.quotation.customerapprovedate=$scope.quotations.customerapprovedate;
//              $scope.quotation.charges = [ {
//                  chargesDetails : []
//              } ];
//              if ($scope.quotations.vessel != null && $scope.quotations.vessel != undefined && $scope.quotations.vessel != '') {
//                  $http.get('app/commonUtility/voyageList?vesselCode='+$scope.quotations.vessel).success(function(datas) {
//                      $scope.voyageList = datas;
//                      $scope.voyage = $scope.quotations.voyage;
//                      var obj = $filter('filter')($scope.voyageList, {
//                          id : $scope.quotations.voyage
//                      },true);
//                      $scope.quotation.voyage = $scope.quotations.voyage;
//                  }).error(function(data) {
//
//                  });
//              }
//              angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {
//
//                  var table = {
//                      select : '',
//                      service : chargesDetail.sectorCode,
//                      pol : chargesDetail.pol,
//                      pod : chargesDetail.pod,
//                      payer : chargesDetail.payerCode,
//                      subValidfroms : chargesDetail.validFrom,
//                      subValidTos : chargesDetail.validTill,
//                      handson : chargesDetail.handson,
//                      remarks : chargesDetail.remarks,
//                      payment : chargesDetail.payment,
//                      termsofshipment : chargesDetail.termsofshipment,                                    
//                      portList : chargesDetail.portList,
//                      //payerList : chargesDetail.payerList,
//                      slotloss : chargesDetail.slotloss,
//                      disabled:false,
//                      reqStatus:chargesDetail.reqStatus,
//                      phcpayer:chargesDetail.phcpayer,
//                      thcqahmdpayer :chargesDetail.thcqahmdpayer,
//                      thcjeapayer:chargesDetail.thcjeapayer,
//                      thcuqrpayer:chargesDetail.thcuqrpayer,
//                      ipapayer:chargesDetail.ipapayer,
//                      qty1:chargesDetail.qty1,
//                      qty2:chargesDetail.qty2,
//                      qty3:chargesDetail.qty3,
//                      rate1:chargesDetail.rate1,
//                      rate2:chargesDetail.rate2,
//                      rate3:chargesDetail.rate3,
//                      trans:chargesDetail.trans,
//                      pricingremarks:chargesDetail.pricingremarks,
//                      
//                  }
//                  
//                  if(chargesDetail.reqStatus != 'WAITING'){
//                      table.disabled=true;
//                  }
//                  
//                  var size = [];
//                  $scope.quotation.charges[0].chargesDetails.push(table);
//
//              });
//              $http.get('app/Quotation/handsonData').success(function(datas) {
//                  if (datas.success == true) {
//                      var data = datas.ldata;
//                      $scope.surcharge = data[0].surchargeDefault;
//                      $scope.surchargesData = data[0].surchargeDefault;
//                      $scope.defaultdata = angular.copy($scope.surchargesData);
//                      $scope.container = data[0].container;
//                      $scope.getSurchargeNOTDefault = data[0].surcharge;
//                      angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {
//
//                          $scope.quotation.charges[0].chargesDetails[index].payer = $scope.quotations.charges[0].chargesDetails[index].payerCode;
//                          $scope.quotation.voyage = $scope.quotations.voyage;
//                          
//                          if (Array.isArray(chargesDetail.handson) && chargesDetail.handson.length > 0 && $scope.MRG_number !='' &&  $scope.MRG_number != undefined)
//                          {
//                              handMrg(rowIndex,'handson',chargesDetail.handson, $scope.container, chargesDetail.approveby,$scope.MRG_number);
//
//                          } else 
//                          {
//                              logger.logError("No MRG Charges Available for the Particular POL,POD,Valid From and Valid Till");
//                          }
//                          $('#subValidToDate' + index).datetimepicker({
//                              format : 'DD/MM/YYYY',
//                              pickTime : false,
//                              minDate: "01/01/2015"
//                          })
//                          $("#subValidToDate" + index).on("dp.change", function(e) {
//                              var from = $("#subValidfrom" + index).val();
//                              var date = from.split("/");
//                              from = new Date(date[2], date[1] - 1, date[0]);
//                              var to = e.date._d;
//                              if (to < from) {
//                                  logger.logError("Please Select Valid To greater then  Valid From");
//                                  $("#subValidTo" + index).val('');
//                              }
//                          
//                              $scope.quotation.charges[0].chargesDetails[index].subValidTos=$("#subValidTo" + index).val();
//                          });
//                          $('#subValidfromDate' + index).datetimepicker({
//                              format : 'DD/MM/YYYY',
//                              pickTime : false,
//                              minDate: "01/01/2015"
//                          })
//                          $("#subValidfromDate" + index).on("dp.change", function(e) {
//                              var to = $("#subValidTo" + index).val();
//                              var date = to.split("/");
//                              to = new Date(date[2], date[1] - 1, date[0]);
//
//                              var from = e.date._d;
//                              if (to < from) {
//                                  logger.logError("Please Select Valid From less then  Valid To");
//                                  $("#subValidfrom" + index).val('');
//
//                              }
//                              $scope.quotation.charges[0].chargesDetails[index].subValidfroms=$("#subValidfrom" + index).val();
//
//                          });
//                      });
//                      
//                      setTimeout(function() {
//                          //$scope.oldMRGData = angular.copy($scope.quotations.charges[0].chargesDetails);
//                          
//                          sharedDataService.setOldMRGData(
//                                  angular.copy($scope.quotations.charges[0].chargesDetails)
//                              );
//                          console.log("OLD MRG DATA FIXED:", $scope.oldMRGData);
//                      }, 300);
//
//                  }
//              }).error(function(data) {
//
//              });
//
//          }).error(function(data) {
//
//          });
//
//	    }
//	   
	   
	   
	   
	   function handMrg(index,handsontable, data, container,approved,MRG_number) {
		  //  const mrgNumber = data && data.length > 0 ? data[0].mrg_number || '' : '';
		   const mrgNumber = MRG_number;
		    
		    $("#handsonMRG" + index)
	        .html(`<div class="mrg-header"><strong>MRG Number: ${mrgNumber}</strong></div><div class="table-wrapper"></div>`);

	      var $container = $("#handsonMRG" + index + " .table-wrapper").handsontable({
	            data : data,
	            fillHandle : false,
	            // 🚫 No extra blank row
	            minSpareRows: 0,

	            // 🚫 Disable context menu (no row/col ops)
	            contextMenu: false,

	            // 🚫 Disable column sorting, editing, etc.
	            manualColumnResize: false,
	            manualRowResize: false,
	            readOnly: true,    // 👈 this locks every cell
	            disableVisualSelection: true,

	            minSpareRows : 1,
	            colHeaders : ["TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" ],
	            colWidths : [ 200, 50, 50, 50, 50, 50, 50, 100 ],
	            columns : [ {

	                "data" : "Type",
	                "type" : 'autocomplete',
	                "source" : $scope.getSurchargeNOTDefault,
	                "strict" : false
	            }, {
	                "data" : "M20",
	                "format" : "0.000",
	                "type" : "numeric",
	                "default" : 0.0
	            }, {
	                "data" : "M40",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {
	                "data" : "M45",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {
	                "data" : "D20",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {
	                "data" : "D40",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {
	                "data" : "D45",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {

	                "data" : "nilvalues",
	                "type" : 'autocomplete',
	                "source" : [ "NIL" ],
	                "strict" : false
	            } ],
	            autoWrapRow : true,
	            contextMenu : false,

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

	            },
	            cells : function(r, c, prop) {
	                var cellProperties = {};

	                if (approved != '' && approved != null && approved != undefined && approved != 'null') {
	                    cellProperties.readOnly = true;
	                    cellProperties.contextMenu = false; 
	                }
	                return cellProperties;
	            }

	        });
	 
	       
	    }
	   
	   
	   
	   function hideActivePapers(index, handsontable, data, container,approved) {

	        var hot = $("#handson" + index).handsontable({
	            data : data,
	            fillHandle : false,

	            minSpareRows : 1,
	            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL" ],
	            colWidths : [ 200, 50, 50, 50, 50, 50, 50,100 ],
	            columns : [ {

	                "data" : "Type",
	                "type" : 'autocomplete',
	                "source" : $scope.getSurchargeNOTDefault,
	                "strict" : false
	            }, {
	                "data" : "M20",
	                "format" : "0.000",
	                "type" : "numeric",
	                "default" : 0.0
	            }, {
	                "data" : "M40",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {
	                "data" : "M45",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {
	                "data" : "D20",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {
	                "data" : "D40",
	                "format" : "0.000",
	                "type" : "numeric"
	            }, {
	                "data" : "D45",
	                "format" : "0.000",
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
	               
	                if(approved!='' && approved !=null && approved!=undefined && approved!='null'){
	                    cellProperties.readOnly = true;
	                }
	                return cellProperties;
	            }

	        });

	    }
	   
	
//    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].service', function(newValue, oldValue) {
//        $scope.quotation.charges[0].chargesDetails[$scope.$index].portList =[];
//        if (newValue != '' && newValue != undefined) {
//            $http.post('app/Quotation/getServicePort', newValue).success(function(data) {
//                $scope.quotation.charges[0].chargesDetails[$scope.$index].portList = data;
//            }).error(function(data) {
//
//            });
//            $http.post('app/customerRateRequest/getServicePort', newValue).success(function(datasagent) {
//                $scope.quotation.charges[0].chargesDetails[$scope.$index].polportList = datasagent;
//            }).error(function(datasagent) {
//
//            });
//            
//        } else {
//            $http.get('app/Quotation/getPort').success(function(datas) {
//                $scope.quotation.charges[0].chargesDetails[$scope.$index].portList = datas.lQuotationBean;
//            }).error(function(data) {
//
//            });
//           
//            $http.get('app/customerRateRequest/polport').success(function(datas) {
//                $scope.quotation.charges[0].chargesDetails[$scope.$index].polportList = datas.commonUtilityBean;
//
//            }).error(function(data) {
//
//            });
//        }
//
//    });

  /*  $scope.$watch('quotation.charges[0].chargesDetails[trIndex].pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            if (!$scope.edit) {
                $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList = [];
                $scope.quotation.charges[0].chargesDetails[$scope.$index].payer = '';
                $scope.payerPorts = {
                    mloCode : $scope.quotation.mloCode,
                    pol : newValue,
                    pod : ''
                }
            } else {
                $scope.payerPorts = {
                    mloCode : $scope.quotation.mloCode,
                    pol : newValue,
                    pod : ''
                }
            }
            var pod = $scope.quotation.charges[0].chargesDetails[$scope.$index].pod;
            if (pod != null && pod != '' && pod != undefined && pod != '') {
                if (pod == newValue) {
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].pol = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                var colHeaderList = $("#handson" + $scope.$index).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + pod + ")";
                    $("#handson" + $scope.$index).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }

                if (!$scope.edit) {
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList = [];
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payer = '';
                    $scope.payerPorts = {
                        mloCode : $scope.quotation.mloCode,
                        pol : newValue,
                        pod : pod,
                        quotationNo:$stateParams.quotationNo
                    }
                    handpervQuot($scope.$index, $scope.payerPorts);
                } else {
                    $scope.payerPorts = {
                        mloCode : $scope.quotation.mloCode,
                        pol : newValue,
                        pod : pod,
                        quotationNo:$stateParams.quotationNo
                    }
                    handpervQuot($scope.$index, $scope.payerPorts);
                }

            
               

            }
            
            $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {

                $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList = payerPortsdata.lQuotationBean;

            }).error(function(data) {

            });

        } else {

        }

    });*/
    function handpervQuot(index, payerPorts) {
        $http.post('app/customerRateRequest/getPerviousCustomerRateReq', payerPorts).success(function(payerPortsdata) {

            var $container = $("#handsonPrev" + index);
            var type = "";
            if (payerPortsdata.ldata.length > 0) {
                type = payerPortsdata.ldata[0].QUOT
            }
            $container.handsontable({
                data : payerPortsdata.ldata,
                colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
                columns : [ {

                    "data" : "Type",
                    readOnly : true
                }, {
                    "data" : "M20",
                    readOnly : true
                }, {
                    "data" : "M40",
                    readOnly : true
                }, {
                    "data" : "M45",
                    readOnly : true
                }, {
                    "data" : "D20",
                    readOnly : true
                }, {
                    "data" : "D40",
                    readOnly : true
                }, {
                    "data" : "D45",
                    readOnly : true
                } ],
            });

        }).error(function(data) {

        });
    }

//    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].payer', function(newValue, oldValue) {
//        if (newValue != '' && newValue != undefined) {
//           /* var obj = $filter('filter')($scope.quotation.charges[0].chargesDetails[$scope.$index].payerList, {
//                id : newValue
//            });*/
//            var obj = $filter('filter')($scope.quotation.payerList, {
//                id : newValue
//            });
//            if (obj!=undefined && obj.length > 0) {
//                $scope.quotation.charges[0].chargesDetails[$scope.$index].payment = obj[0].payment;
//            }
//
//        } else {
//
//        }
//
//    });

//    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].pod', function(newValue, oldValue) {
//        if (newValue != '' && newValue != undefined) {
//
//            var pol = $scope.quotation.charges[0].chargesDetails[$scope.$index].pol;
//            if (pol != null && pol != '' && pol != undefined && pol != '') {
//                if (pol == newValue) {
//                    $scope.quotation.charges[0].chargesDetails[$scope.$index].pod = '';
//                    logger.logError("Please select different POL and POD");
//                    return false;
//                }
//                var colHeaderList = $("#handson" + $scope.$index).handsontable("getColHeader");
//                if (colHeaderList != undefined && colHeaderList.length > 0) {
//                    colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + newValue + ")";
//                    $("#handson" + $scope.$index).handsontable("updateSettings", {
//                        colHeaders : colHeaderList
//                    });
//                }
//
//                if (!$scope.edit) {
//                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList = [];
//                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payer = '';
//                    $scope.payerPorts = {
//                        mloCode : $scope.quotation.mloCode,
//                        pol : pol,
//                        pod : newValue,
//                        quotationNo:$stateParams.quotationNo
//                    }
//                    handpervQuot($scope.$index, $scope.payerPorts);
//                } else {
//
//                    $scope.payerPorts = {
//                        mloCode : $scope.quotation.mloCode,
//                        pol : pol,
//                        pod : newValue,
//                        quotationNo:$stateParams.quotationNo
//                    }
//                    handpervQuot($scope.$index, $scope.payerPorts);
//                }
//
//              /*  $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {
//
//                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList = payerPortsdata.lQuotationBean;
//
//                }).error(function(data) {
//
//                });*/
//
//              
//            }
//
//        } else {
//
//        }
//
//    });

});

app.controller('customerRateReqViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
    $scope.isCustomer = false;
    var quotation = $stateParams.quotationNo;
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
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
        $scope.userDetails=comdatas;
    }).error(function(datas){
        logger.logError("Error");
    });
    $scope.lQuotationobj = [];
    $http.post('app/customerRateRequest/getQuotationDetails', quotation).success(function(data) {
        console.log(data);
        $scope.lQuotationobj = data.lQuotationBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.cancel = function() {
        $location.path("/customerRateRequest/list");

    };

    $scope.saveAs = function(quotationNo) { 
        $location.path("/customerRateRequest/copy/" + quotation);     
        }
});

app.controller('customerResposeViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
    $scope.isCustomer = true;
    var quotation = $stateParams.quotationNo;
   
    $scope.lQuotationobj = [];
    $http.post('app/customerRateRequest/getQuotationDetails', quotation).success(function(data) {
        console.log(data);
        $scope.lQuotationobj = data.lQuotationBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.quotation={
            files:[]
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
        }
        
		if (obj != undefined && obj.length > 0) {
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
    $scope.custPortPairResponse =function(objTransrowItem,status){
        
        $('#acceptbutton').attr('disabled', true);
        $('#rejectbutton').attr('disabled', true);
        $('#rowreject').attr('disabled', true);
        $('#rowaccept').attr('disabled', true);    
        
        var quotation = $scope.lQuotationobj[0];
        
        
        quotation.reqStatus = status;
        quotation.qpp_id = objTransrowItem.qpp_id;
        if (status == 'A') {
           
        }
        if($scope.companyCode=='C0001'){
            
 if($scope.files.length>0){
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotationNo);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $http.post('app/customerRateRequest/updateRemarks', $scope.lQuotationobj).success(function(data) {
                            $http.post('app/customerRateRequest/updateCustomereachportpairResponse', quotation).success(function(data) {
                                if(data.success==true){
                                if (status == 'A') {
                                    logger.logSuccess("Acceptance mail has been sent Successfully");                
                                } else {
                                    logger.logSuccess("Rejection mail has been sent Successfully");
                                }
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                                $location.path("/customerRateRequest/list");
                                }else{
                                    logger.logError(data.message);
                                }
                           
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            });
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                        });
                    }
                });
                });
                
                    }
 else{
     $http.post('app/customerRateRequest/updateRemarks', $scope.lQuotationobj).success(function(data) {
         $http.post('app/customerRateRequest/updateCustomereachportpairResponse', quotation).success(function(data) {
             if(data.success==true){
             if (status == 'A') {
                 logger.logSuccess("Acceptance mail has been sent Successfully");                
             } else {
                 logger.logSuccess("Rejection mail has been sent Successfully");
             }
             $('#acceptbutton').attr('disabled', false);
             $('#rejectbutton').attr('disabled', false);
             $('#rowreject').attr('disabled', false);
             $('#rowaccept').attr('disabled', false);    
             
             $location.path("/customerRateRequest/list");
             }else{
                 logger.logError(data.message);
                 $('#acceptbutton').attr('disabled', false);
                 $('#rejectbutton').attr('disabled', false);
                 $('#rowreject').attr('disabled', false);
                 $('#rowaccept').attr('disabled', false);    
                 
             }
        
         }).error(function(data) {
             logger.logError("Error Please Try Again");
             $('#acceptbutton').attr('disabled', false);
             $('#rejectbutton').attr('disabled', false);
             $('#rowreject').attr('disabled', false);
             $('#rowaccept').attr('disabled', false);    
             
         });
     }).error(function(data) {
         logger.logError("Error Please Try Again");
         $('#acceptbutton').attr('disabled', false);
         $('#rejectbutton').attr('disabled', false);
         $('#rowreject').attr('disabled', false);
         $('#rowaccept').attr('disabled', false);    
         
     });
 }
 
            
        }else{
 if($scope.files.length>0){
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotationNo);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $http.post('app/customerRateRequest/updateCustomereachportpairResponse', quotation).success(function(data) {
                            if(data.success==true){
                            if (status == 'A') {
                                logger.logSuccess("Acceptance mail has been sent Successfully");                
                            } else {
                                logger.logSuccess("Rejection mail has been sent Successfully");
                            }
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                            $location.path("/customerRateRequest/list");
                            }else{
                                logger.logError(data.message);
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            }
                       
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                        });
                    }
                });
                });
                
                    }else{
                        $http.post('app/customerRateRequest/updateCustomereachportpairResponse', quotation).success(function(data) {
                            if(data.success==true){
                            if (status == 'A') {
                                logger.logSuccess("Acceptance mail has been sent Successfully");                
                            } else {
                                logger.logSuccess("Rejection mail has been sent Successfully");
                            }
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                            $location.path("/customerRateRequest/list");
                            }else{
                                logger.logError(data.message);
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            }
                       
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                        });
                    }
          
        }
       
  

    
        
    }
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
    }).error(function(datas){
        logger.logError("Error");
    });
    $scope.custResponse = function(status) {
        $('#acceptbutton').attr('disabled', true);
        $('#rejectbutton').attr('disabled', true);
        $('#rowreject').attr('disabled', true);
        $('#rowaccept').attr('disabled', true);    
        

        var quotation = $scope.lQuotationobj[0];
        quotation.reqStatus = status;
        
        if (status == 'A') {
            if($scope.files.length>0){/*
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotationNo);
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
                
                    */}
        }
        if($scope.companyCode=='C0001'){
if($scope.files.length>0){
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotationNo);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $http.post('app/customerRateRequest/updateRemarks', $scope.lQuotationobj).success(function(data) {
                            $http.post('app/customerRateRequest/updateCustomerResponse', quotation).success(function(data) {
                                if(data.success==true){
                                if (status == 'A') {
                                    logger.logSuccess("Acceptance mail has been sent Successfully");
                                   
                                } else {
                                    logger.logSuccess("Rejection mail has been sent Successfully");
                                }
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                                $location.path("/customerRateRequest/list");
                                }else{
                                    logger.logError(data.message);
                                    $('#acceptbutton').attr('disabled', false);
                                    $('#rejectbutton').attr('disabled', false);
                                    $('#rowreject').attr('disabled', false);
                                    $('#rowaccept').attr('disabled', false);    
                                    
                                }
                                // quotation.quotationNo);
                                // console.log(data)

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            });
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
                    }
                });
                });
                
                    }else{
                        $http.post('app/customerRateRequest/updateRemarks', $scope.lQuotationobj).success(function(data) {
                            $http.post('app/customerRateRequest/updateCustomerResponse', quotation).success(function(data) {
                                if(data.success==true){
                                if (status == 'A') {
                                    logger.logSuccess("Acceptance mail has been sent Successfully");
                                   
                                } else {
                                    logger.logSuccess("Rejection mail has been sent Successfully");
                                }
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                                $location.path("/customerRateRequest/list");
                                }else{
                                    logger.logError(data.message);
                                    $('#acceptbutton').attr('disabled', false);
                                    $('#rejectbutton').attr('disabled', false);
                                    $('#rowreject').attr('disabled', false);
                                    $('#rowaccept').attr('disabled', false);    
                                    
                                }
                                // quotation.quotationNo);
                                // console.log(data)

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            });
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            });
                    }
            
        }else{
if($scope.files.length>0){
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotationNo);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $http.post('app/customerRateRequest/updateCustomerResponse', quotation).success(function(data) {
                            if(data.success==true){
                            if (status == 'A') {
                                logger.logSuccess("Acceptance mail has been sent Successfully");
                               
                            } else {
                                logger.logSuccess("Rejection mail has been sent Successfully");
                            }
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                            $location.path("/customerRateRequest/list");
                            }else{
                                logger.logError(data.message);
                                $('#acceptbutton').attr('disabled', false);
                                $('#rejectbutton').attr('disabled', false);
                                $('#rowreject').attr('disabled', false);
                                $('#rowaccept').attr('disabled', false);    
                                
                            }
                            // quotation.quotationNo);
                            // console.log(data)

                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                            $('#acceptbutton').attr('disabled', false);
                            $('#rejectbutton').attr('disabled', false);
                            $('#rowreject').attr('disabled', false);
                            $('#rowaccept').attr('disabled', false);    
                            
                        });
                    }
                });
                });
}
else{
    $http.post('app/customerRateRequest/updateCustomerResponse', quotation).success(function(data) {
        if(data.success==true){
        if (status == 'A') {
            logger.logSuccess("Acceptance mail has been sent Successfully");
           
        } else {
            logger.logSuccess("Rejection mail has been sent Successfully");
        }
        $('#acceptbutton').attr('disabled', false);
        $('#rejectbutton').attr('disabled', false);
        $('#rowreject').attr('disabled', false);
        $('#rowaccept').attr('disabled', false);    
        
        $location.path("/customerRateRequest/list");
        }else{
            logger.logError(data.message);
            $('#acceptbutton').attr('disabled', false);
            $('#rejectbutton').attr('disabled', false);
            $('#rowreject').attr('disabled', false);
            $('#rowaccept').attr('disabled', false);    
            
        }
        // quotation.quotationNo);
        // console.log(data)

    }).error(function(data) {
        logger.logError("Error Please Try Again");
        $('#acceptbutton').attr('disabled', false);
        $('#rejectbutton').attr('disabled', false);
        $('#rowreject').attr('disabled', false);
        $('#rowaccept').attr('disabled', false);    
        
    });
}
        }
       
    };

    $scope.cancel = function() {
        $location.path("/customerRateRequest/list");

    };
    
    $scope.saveAs = function(quotationNo) { 
        $location.path("/customerRateRequest/copy/" + quotation);     
        }

});

