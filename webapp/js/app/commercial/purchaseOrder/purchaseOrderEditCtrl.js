app.controller('purchaseOrderEditCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties,toaster,$filter,$timeout) {

    $scope.viewDisable=true;
    $scope.physicalSupplierList=[];
    $scope.portList=[];
    $scope.purchaseOrder={
            purchaseOrderNo : '',
            vessel : '',
            vesselId : '',
            voyage : '',
            supplierDate : '',
            supplierName : '',
            totalBunkerQty : '',
            totalBunkerValue : '',
            remarks : '',
            contactPerson : '',
            port : '',
            address : '',
            telephoneNo : '',
            faxNo : '',
            supplierCode : '',
            requestNo : '',
            supplyDate : '',
            bunkerConf : '',
            physicalSupplier:'',
            nominationDate :'',
            marketRate :'',
            bndNo :'',
            attachment:'',
            creditNo :'',
            portSubField : '',
            purchaseTable : [],
            uploadfiles : []
    }

   $scope.getDropdownvalue1 = function() {       
         $http.get('bunkerRequest/getport').success(function(datas) {           
             $scope.portList = datas.portofSupplyList;
            }).error(function(datas) {
         });
     }
     $scope.getDropdownvalue1();
    
    $scope.cancel=function(){
        $state.go('app.commercial.purchaseOrder.list');
    }
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
    $('.nominateddatetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
     $scope.sDays = [  {"id" : "0","text" : "0"},{"id" : "1","text" : "1"},{"id" : "2","text" : "2"},{"id" : "3","text" : "3"},{"id" : "4","text" : "4"},
                           {"id" : "5","text" : "5"},{"id" : "6","text" : "6"},{"id" : "7","text" : "7"},{"id" : "8","text" : "8"},
                           {"id" : "9","text" : "9"},{"id" : "10","text" : "10"},{"id" : "11","text" : "11"},{"id" : "12","text" : "12"},
                           {"id" : "13","text" : "13"},{"id" : "14","text" : "14"},{"id" : "15","text" : "15"},{"id" : "16","text" : "16"},
                           {"id" : "17","text" : "17"},{"id" : "18","text" : "18"},{"id" : "19","text" : "19"},{"id" : "20","text" : "20"},
                           {"id" : "21","text" : "21"},{"id" : "22","text" : "22"},{"id" : "23","text" : "23"},{"id" : "24","text" : "24"},
                           {"id" : "25","text" : "25"},{"id" : "26","text" : "26"},{"id" : "27","text" : "27"},{"id" : "28","text" : "28"},
                           {"id" : "29","text" : "29"},{"id" : "30","text" : "30"},{"id" : "31","text" : "31"},{"id" : "32","text" : "32"},
                           {"id" : "33","text" : "33"},{"id" : "34","text" : "34"},{"id" : "35","text" : "35"},{"id" : "36","text" : "36"},
                           {"id" : "37","text" : "37"},{"id" : "38","text" : "38"},{"id" : "39","text" : "39"},{"id" : "40","text" : "40"},
                           {"id" : "41","text" : "41"},{"id" : "42","text" : "42"},{"id" : "43","text" : "43"},{"id" : "44","text" : "44"},
                           {"id" : "45","text" : "45"},{"id" : "46","text" : "46"},{"id" : "47","text" : "47"},{"id" : "48","text" : "48"},
                           {"id" : "49","text" : "49"},{"id" : "50","text" : "50"},{"id" : "51","text" : "51"},{"id" : "52","text" : "52"},
                           {"id" : "53","text" : "53"},{"id" : "54","text" : "54"},{"id" : "55","text" : "55"},{"id" : "56","text" : "56"},
                           {"id" : "56","text" : "56"},{"id" : "57","text" : "57"},{"id" : "58","text" : "58"},{"id" : "59","text" : "59"},
                           {"id" : "60","text" : "60"}]; 
    
    var purchaseId = $location.search().purchaseId;
    $http.post('purchaseOrder/edit',purchaseId).success(function(result) {
        console.log(result);
        if(result.success == true){
            $scope.purchaseOrder=result.purchaseOrderBean;
//            $scope.voyage($scope.purchaseOrder.vesselId);
            $scope.calculateQty();
        }else{
            logger.logError("Error in edit");
        }
    });
    
    $scope.getvoyage=function(){
        $http.get('purchaseOrder/voyageList').success(function(response) {
            if(response.success == true){
                $scope.voyageList=response.voyageList;
            }else{
                logger.logError("Error in Voyage List");
            }
        })
        
         
       
    }
    $scope.getvoyage();
    $scope.getPhysicalSupplierValues=function(){
        $http.get('purchaseOrder/getPhysicalSupplierList').success(function(response) {
            if(response.success == true){
                $scope.physicalSupplierList=response.physicalSupplierList;
                console.log("$scope.physicalSupplierList:::::::::::::::");
                console.log($scope.physicalSupplierList);              
            }else{
                logger.logError("Error in Physical Supplier List");
            }
        })
    }
    $scope.getPhysicalSupplierValues();
    /**
     * auto suggest text box for 'physicalSupplier' field
     */
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    
    $scope.uploadfiles=[];
    $scope.purchaseOrder.uploadfiles=[];
    $scope.adduploadfiles=function(){
        var obj =[]

		// Ensure a file is selected before validating
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
			return;
		}

		// Client-side file format & size validation (ported from GFS adduploadfiles)
		// allowedExtensions kept in sync with PurchaseOrderController.saveuploadfile
		var allowedExtensions = /\.(pdf|xlsx|xls|png|jpg|jpeg|msg|eml)$/i;
		var maxSize = 10 * 1024 * 1024; // 10 MB
		var fileName = $scope.excelfile.name.trim();

		if (!allowedExtensions.test(fileName)) {
			logger.logError("Invalid file format: " + fileName +
				". Allowed formats: PDF, XLSX, XLS, PNG, JPG, JPEG, MSG, EML");
			return;
		}

		if ($scope.excelfile.size > maxSize) {
			logger.logError("File size exceeds 10 MB: " + fileName);
			return;
		}

		obj = $filter('filter')($scope.purchaseOrder.uploadfiles, {
			filename: $scope.excelfile.name
		}, true);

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
							$scope.uploadfiles.push($scope.excelfile);
							if ($scope.purchaseOrder.uploadfiles == undefined || $scope.purchaseOrder.uploadfiles == null || $scope.purchaseOrder.uploadfiles == '') {
								$scope.purchaseOrder.uploadfiles = [];
							}
							$scope.purchaseOrder.uploadfiles.push({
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
    
    $scope.deleteuploadfiles = function(filename) {
        // Check if the file is already saved in backend (has filepath)
        var isExistingFile = false;
        angular.forEach($scope.purchaseOrder.uploadfiles, function(row) {
            if (row.filename === filename && row.filepath && row.filepath !== '') {
                isExistingFile = true;
            }
        });

        if (isExistingFile) {
            // Ask confirmation before deleting an already saved file
            var isConfirm = confirm("Are you sure you want to delete this saved file?");
            if (isConfirm) {
                var deleteObj = {
                    purchaseOrderNo: $scope.purchaseOrder.purchaseOrderNo,
                    filename: filename
                };
                
                // Call backend API to physically delete the file
                $http.post('purchaseOrder/deleteuploadedFiles', deleteObj).success(function(result) {
                    if (result === true || result === 'true') {
                        logger.logSuccess("File deleted successfully!");
                        $scope.removeFileFromList(filename);
                    } else {
                        logger.logError("Failed to delete file from server.");
                    }
                }).error(function() {
                    logger.logError("Error in deleting file.");
                });
            }
        } else {
            // If it's a newly added file (not saved yet), just remove from UI array
            $scope.removeFileFromList(filename);
        }
    };

    // Helper function to remove file from arrays
    $scope.removeFileFromList = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        
        angular.forEach($scope.uploadfiles, function(row) {
            if (filename !== row.name) {
                $scope.tempfiles.push(row);
            }
        });
        
        angular.forEach($scope.purchaseOrder.uploadfiles, function(row) {
            if (filename !== row.filename) {
                $scope.tempfilename.push(row);
            }
        });
        
        $scope.uploadfiles = $scope.tempfiles;
        $scope.purchaseOrder.uploadfiles = $scope.tempfilename;
    };
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    $scope.fetchSelectedPhysicalSupplier = function($model,purchaseOrder){
        if($scope.physicalSupplierList.length>0){
            angular.forEach($scope.physicalSupplierList, function(key,index){
                if ($model === key.id){
                    purchaseOrder.physicalSupplier = key.id;    
                }else{
                    purchaseOrder.physicalSupplier=$model;
                }  
            })
              
            
        }else{
            purchaseOrder.physicalSupplier=$model;
        }
        return purchaseOrder.physicalSupplier;
      }
    
    $scope.addPhysicalSupplier = function(newPhysicalSupplierValue){
        if(newPhysicalSupplierValue!="" && newPhysicalSupplierValue!=undefined && newPhysicalSupplierValue!=null){
            $http.post('purchaseOrder/addPhysicalSupplier?newPhysicalSupplier='+newPhysicalSupplierValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Physical Supplier Updated Successfully");
                    $scope.getPhysicalSupplierValues();
                    $scope.purchaseOrder.physicalSupplier=newPhysicalSupplierValue;
                }else{
                    logger.logError("Physical Supplier Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Physical Supplier..!");
        }
       
    }
    
    $scope.calculateQty=function(qtySupplied,$index,row){
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        for(var i=0;i<table.length;i++){
        if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006"|| $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }
    } else if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT013"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) - parseFloat(Math.abs($scope.purchaseOrder.purchaseTable[i].amount));
        }
    } else{
        if($scope.purchaseOrder.purchaseTable[i].qtySupplied!=0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied!=""){
            totalBunkerQty = parseFloat(totalBunkerQty) + parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied);
            
               $scope.purchaseOrder.purchaseTable[i].amount = (parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied) * parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit)).toFixed(3);
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }else{
            $scope.purchaseOrder.purchaseTable[i].amount=0;
        }  
    }
       
    $scope.purchaseOrder.totalBunkerQty=parseFloat(totalBunkerQty);
    $scope.purchaseOrder.totalBunkerValue=parseFloat(totalBunkerValue).toFixed(3);
        }
         
    }
    
    $scope.update=function(purchaseOrderForm,purchaseOrder){
        debugger;
        $scope.purchaseOrder.nominationDate = $('#nominationDate').val();
        $scope.purchaseOrder.supplierDate = $('#supplierDate').val();
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
            if (row.typeOfFuel == 'FO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)) {
                row.bunkerId = "BT005";
            }else if(row.typeOfFuel == 'GO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT006';
            }else if(row.typeOfFuel == 'Barging Fee' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT015';
            }else if(row.typeOfFuel == 'Credit Note' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT013';
            }else if(row.typeOfFuel == 'Miscellaneous' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT004';
            }        
        });
        console.log($scope.purchaseOrder);
        $http.post('purchaseOrder/update',$scope.purchaseOrder).success(function(response) {
            if(response.success == true){
                $scope.cancelb();
                logger.logSuccess("Purchase Order Updated Successfully");
                angular.forEach($scope.uploadfiles, function(uploadfiles, index) {
				    var frmData = new FormData();
				    frmData.append("file", uploadfiles);
				    
				    frmData.append("purchaseOrderNo", $scope.purchaseOrder.purchaseOrderNo); 
				    
				    $.ajax({
				        type: "POST",
				        url: "purchaseOrder/saveuploadfile", 
				        data: frmData,
				        contentType: false,
				        processData: false,
				        success: function(result) {
				            logger.logSuccess("File Uploaded Sucessfully!");
				            $location.path("/purchaseOrder/list");
				        }
				    });
				});
                logger.logSuccess("Updated Sucessfully");

              
            }else{
                logger.logError("Error in Voyage List");
            }
        })
    }
    
    $scope.cancelb = function() {
        $state.go("app.commercial.purchaseOrder.list");
    }
    
    $scope.reset=function(){
        $http.post('purchaseOrder/edit',purchaseId).success(function(result) {
            console.log(result);
            if(result.success == true){
                $scope.purchaseOrder=result.purchaseOrderBean;
            }else{
                logger.logError("Error in edit");
            }
        });
    }
    
    $scope.printPurchaseOrder = function(purchaseOrderNo){
        var url = 'purchaseOrder/print?purchaseOrderNo=' + purchaseOrderNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    //$scope.fuelType = ['FO BARGING FEE','GO BARGING FEE','Credit Note'];
    $scope.fuelType = ['Barging Fee','Credit Note','Miscellaneous'];
    $scope.addRowCnt = 0;
    $scope.Fo = 'N';$scope.Bo = 'N';$scope.cN = 'N';$scope.misC = 'N';
    
    $scope.addRow = function(credittables) {
        var len = credittables.length;        
        angular.forEach( credittables, function( row, index ) {
            if ( row.typeOfFuel == 'FO BARGING FEE' ) {
                $scope.Fo = 'Y';
            } else if ( row.typeOfFuel == 'GO BARGING FEE' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Barging Fee' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Credit Note' ) {
                $scope.cN = 'Y';
            } else if ( row.typeOfFuel == 'Miscellaneous' ) {
                $scope.misC = 'Y';
            }
        });
        if($scope.addRowCnt < 2 && ($scope.Fo == 'N' || $scope.Bo == 'N' || $scope.cN == 'N' || $scope.misC == 'N')){
           
/*            if ($scope.Fo == 'N' && !( 'FO BARGING FEE' in $scope.fuelType )) {
                $scope.fuelType.push('FO BARGING FEE');
            }if($scope.Bo == 'N' && !( 'GO BARGING FEE' in $scope.fuelType )){
                $scope.fuelType.push('GO BARGING FEE');
            }*/
            
            var table = {
                    section:'',
                    typeOfFuel:'',
                    qtyReq:0,
                    grade:'-',
                    amountUnit:'',
                    bunkerId:'',
                    qtySupplied:0,
                    marketRateDtl:0,
					bwPlattsPort : '',
                    amount:'',
                    tableAdd:'Y'
                 };
            table.siNo = len+1;
            credittables.push(table);
            $scope.addRowCnt = $scope.addRowCnt + 1;
        }
    };
    var list = [];
    $scope.removeRow = function(credittables) {
        debugger;        
        $scope.tablerow = [];
        $scope.fulerow = [];
        angular.forEach(credittables, function(row, index) {
            var check = row.section;
            console.log(index);
            if (check == undefined || check == "" || row.typeOfFuel == 'Fuel Oil' || row.typeOfFuel == 'Gas Oil') {
                $scope.tablerow.push(row);
            } else {
                    list.push(index);
/*                    if (row.typeOfFuel == 'FO BARGING FEE') {
                        $scope.Fo = 'N'; $scope.fulerow = ['GO BARGING FEE'];
                    }else if(row.typeOfFuel == 'GO BARGING FEE'){
                        $scope.Bo = 'N'; $scope.fulerow = ['FO BARGING FEE'];
                    } */
                    if($scope.addRowCnt > 0)
                         $scope.addRowCnt = $scope.addRowCnt - 1;
            }
        });
        $scope.purchaseOrder.purchaseTable = $scope.tablerow;
        //$scope.fuelType = $scope.fulerow;
    };
    
    $scope.calculateTotalAmt = function(rowObj,qtySupplied,$index,row){
        rowObj.amount = rowObj.amountUnit;
        
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        
        for ( var i = 0; i < table.length; i++ ) {


            if ( $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015") {
                if ( $scope.purchaseOrder.purchaseTable[i].amountUnit != 0 && $scope.purchaseOrder.purchaseTable[i].amountUnit != "" ) {
                    $scope.purchaseOrder.purchaseTable[i].amount = parseFloat( $scope.purchaseOrder.purchaseTable[i].amountUnit ) * 1;
                    totalBunkerValue = parseFloat( totalBunkerValue ) + parseFloat( $scope.purchaseOrder.purchaseTable[i].amount );
                }
            } else if ( $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT013" ) {
                if ( $scope.purchaseOrder.purchaseTable[i].amountUnit != 0 && $scope.purchaseOrder.purchaseTable[i].amountUnit != "" ) {
                    $scope.purchaseOrder.purchaseTable[i].amount = parseFloat( $scope.purchaseOrder.purchaseTable[i].amountUnit ) * 1;
                    totalBunkerValue = parseFloat( totalBunkerValue ) - parseFloat( Math.abs( $scope.purchaseOrder.purchaseTable[i].amount ) );
                }
            } else {
                if ( $scope.purchaseOrder.purchaseTable[i].qtySupplied != 0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied != "" ) {
                    totalBunkerQty = parseFloat( totalBunkerQty ) + parseFloat( $scope.purchaseOrder.purchaseTable[i].qtySupplied );

                    $scope.purchaseOrder.purchaseTable[i].amount = ( parseFloat( $scope.purchaseOrder.purchaseTable[i].qtySupplied ) * parseFloat( $scope.purchaseOrder.purchaseTable[i].amountUnit ) ).toFixed( 3 );
                    totalBunkerValue = parseFloat( totalBunkerValue ) + parseFloat( $scope.purchaseOrder.purchaseTable[i].amount );
                }
            }

            $scope.purchaseOrder.totalBunkerQty = parseFloat( totalBunkerQty );
            $scope.purchaseOrder.totalBunkerValue = parseFloat( totalBunkerValue ).toFixed( 3 );

        }
    };
    
    
    $scope.setbunkerid = function(rowObj){
        if(rowObj.typeOfFuel == "FO BARGING FEE"){
            rowObj.bunkerId = "BT005";
        }else if (rowObj.typeOfFuel == "GO BARGING FEE") {
            rowObj.bunkerId = "BT006";
        }else if (rowObj.typeOfFuel == "Barging Fee") {
            rowObj.bunkerId = "BT015";
        } else if (rowObj.typeOfFuel == "Credit Note") {
            rowObj.bunkerId = "BT013";
        } else if (rowObj.typeOfFuel == "Miscellaneous") {
            rowObj.bunkerId = "BT004";
        }
    };
    
    $scope.$watch('purchaseOrder.purchaseTable.typeOfFuel',function(newValue, oldValue){
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
             if(newValue == row.typeOfFuel){
                 row.typeOfFuel = '';
             }
        });
    });
    
})
app.controller('purchaseOrderViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    $scope.viewDisable=true;
    $scope.physicalSupplierList=[];
    $scope.purchaseOrder={
            purchaseOrderNo : '',
            vessel : '',
            vesselId : '',
            voyage : '',
            supplierDate : '',
            supplierName : '',
            totalBunkerQty : '',
            totalBunkerValue : '',
            remarks : '',
            contactPerson : '',
            port : '',
            address : '',
            telephoneNo : '',
            faxNo : '',
            supplierCode : '',
            requestNo : '',
            supplyDate : '',
            bunkerConf : '',
            physicalSupplier:'',
            nominationDate :'',
            marketRate :'',
            bndNo :'',
            purchaseTable : []
    }
    
    $scope.cancel=function(){
        $state.go('app.commercial.purchaseOrder.list');
    }
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
    $('.nominateddatetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
     $scope.sDays = [  {"id" : "0","text" : "0"},{"id" : "1","text" : "1"},{"id" : "2","text" : "2"},{"id" : "3","text" : "3"},{"id" : "4","text" : "4"},
                           {"id" : "5","text" : "5"},{"id" : "6","text" : "6"},{"id" : "7","text" : "7"},{"id" : "8","text" : "8"},
                           {"id" : "9","text" : "9"},{"id" : "10","text" : "10"},{"id" : "11","text" : "11"},{"id" : "12","text" : "12"},
                           {"id" : "13","text" : "13"},{"id" : "14","text" : "14"},{"id" : "15","text" : "15"},{"id" : "16","text" : "16"},
                           {"id" : "17","text" : "17"},{"id" : "18","text" : "18"},{"id" : "19","text" : "19"},{"id" : "20","text" : "20"},
                           {"id" : "21","text" : "21"},{"id" : "22","text" : "22"},{"id" : "23","text" : "23"},{"id" : "24","text" : "24"},
                           {"id" : "25","text" : "25"},{"id" : "26","text" : "26"},{"id" : "27","text" : "27"},{"id" : "28","text" : "28"},
                           {"id" : "29","text" : "29"},{"id" : "30","text" : "30"},{"id" : "31","text" : "31"},{"id" : "32","text" : "32"},
                           {"id" : "33","text" : "33"},{"id" : "34","text" : "34"},{"id" : "35","text" : "35"},{"id" : "36","text" : "36"},
                           {"id" : "37","text" : "37"},{"id" : "38","text" : "38"},{"id" : "39","text" : "39"},{"id" : "40","text" : "40"},
                           {"id" : "41","text" : "41"},{"id" : "42","text" : "42"},{"id" : "43","text" : "43"},{"id" : "44","text" : "44"},
                           {"id" : "45","text" : "45"},{"id" : "46","text" : "46"},{"id" : "47","text" : "47"},{"id" : "48","text" : "48"},
                           {"id" : "49","text" : "49"},{"id" : "50","text" : "50"},{"id" : "51","text" : "51"},{"id" : "52","text" : "52"},
                           {"id" : "53","text" : "53"},{"id" : "54","text" : "54"},{"id" : "55","text" : "55"},{"id" : "56","text" : "56"},
                           {"id" : "56","text" : "56"},{"id" : "57","text" : "57"},{"id" : "58","text" : "58"},{"id" : "59","text" : "59"},
                           {"id" : "60","text" : "60"}]; 
    
    var purchaseId = $location.search().purchaseId;
    $http.post('purchaseOrder/view',purchaseId).success(function(result) {
        console.log(result);
        if(result.success == true){
            $scope.purchaseOrder=result.purchaseOrderBean;
//            $scope.voyage($scope.purchaseOrder.vesselId);
            $scope.calculateQty();
        }else{
            logger.logError("Error in edit");
        }
    });
    
    $scope.getvoyage=function(){
        $http.get('purchaseOrder/voyageList').success(function(response) {
            if(response.success == true){
                $scope.voyageList=response.voyageList;
            }else{
                logger.logError("Error in Voyage List");
            }
        })
        
         
       
    }
    $scope.getvoyage();
    $scope.getPhysicalSupplierValues=function(){
        $http.get('purchaseOrder/getPhysicalSupplierList').success(function(response) {
            if(response.success == true){
                $scope.physicalSupplierList=response.physicalSupplierList;
                console.log("$scope.physicalSupplierList:::::::::::::::");
                console.log($scope.physicalSupplierList);              
            }else{
                logger.logError("Error in Physical Supplier List");
            }
        })
    }
    $scope.getPhysicalSupplierValues();
    /**
     * auto suggest text box for 'physicalSupplier' field
     */
    $scope.fetchSelectedPhysicalSupplier = function($model,purchaseOrder){
        if($scope.physicalSupplierList.length>0){
            angular.forEach($scope.physicalSupplierList, function(key,index){
                if ($model === key.id){
                    purchaseOrder.physicalSupplier = key.id;    
                }else{
                    purchaseOrder.physicalSupplier=$model;
                }  
            })
              
            
        }else{
            purchaseOrder.physicalSupplier=$model;
        }
        return purchaseOrder.physicalSupplier;
      }
    
    $scope.addPhysicalSupplier = function(newPhysicalSupplierValue){
        if(newPhysicalSupplierValue!="" && newPhysicalSupplierValue!=undefined && newPhysicalSupplierValue!=null){
            $http.post('purchaseOrder/addPhysicalSupplier?newPhysicalSupplier='+newPhysicalSupplierValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Physical Supplier Updated Successfully");
                    $scope.getPhysicalSupplierValues();
                    $scope.purchaseOrder.physicalSupplier=newPhysicalSupplierValue;
                }else{
                    logger.logError("Physical Supplier Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Physical Supplier..!");
        }
       
    }
    
    $scope.calculateQty=function(qtySupplied,$index,row){
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        for(var i=0;i<table.length;i++){
        if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006"|| $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }
    } else if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT013"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) - parseFloat(Math.abs($scope.purchaseOrder.purchaseTable[i].amount));
        }
    } else{
        if($scope.purchaseOrder.purchaseTable[i].qtySupplied!=0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied!=""){
            totalBunkerQty = parseFloat(totalBunkerQty) + parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied);
            
               $scope.purchaseOrder.purchaseTable[i].amount = (parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied) * parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit)).toFixed(3);
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }else{
            $scope.purchaseOrder.purchaseTable[i].amount=0;
        }  
    }
       
    $scope.purchaseOrder.totalBunkerQty=parseFloat(totalBunkerQty);
    $scope.purchaseOrder.totalBunkerValue=parseFloat(totalBunkerValue).toFixed(3);
        }
         
    }
    
    $scope.update=function(purchaseOrderForm,purchaseOrder){
        debugger;
        var nomEmpty, supEmpty;
        $scope.purchaseOrder.nominationDate = $('#nominationDate').val();
        $scope.purchaseOrder.supplierDate = $('#supplierDate').val();
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
            if (row.typeOfFuel == 'FO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)) {
                row.bunkerId = "BT005";
            }else if(row.typeOfFuel == 'GO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT006';
            } else if(row.typeOfFuel == 'Barging Fee' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT015';
            }         
            if (row.qtyNominated == null || row.qtyNominated == '' || row.qtyNominated == undefined || row.qtyNominated == 0 || row.qtyNominated < 0) {
                nomEmpty = false;
            } else {
                nomEmpty = true;
            }
            if (row.qtySupplied == null || row.qtySupplied == '' || row.qtySupplied == undefined || row.qtySupplied == 0 || row.qtySupplied < 0) {
                supEmpty = false;
            } else {
                supEmpty = true;
            }
        });
        console.log($scope.purchaseOrder);
        if (!nomEmpty) {
            logger.logError("Please check Nomination Quantity it is zero!");            
        } else if (!supEmpty) {
            logger.logError("Please check Delivered Quantity it is zero!");
        } else if(nomEmpty && supEmpty){
            $http.post('purchaseOrder/update',$scope.purchaseOrder).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Purchase Order Updated Successfully");
                    $scope.cancel();
                }else{
                    logger.logError("Error in Voyage List");
                }
            })
        } else{
            logger.logError("Error in updation");
        }
    }
    
    $scope.viewAndDownloadFile = function(filepath, filename) {
        
        // 1. Get the PO Number based on which screen we are in (View Page or Popup)
        var poNo = "";
        if ($scope.purchaseOrder && $scope.purchaseOrder.purchaseOrderNo) {
            poNo = $scope.purchaseOrder.purchaseOrderNo;
        } else if ($scope.poQuantityDetails && $scope.poQuantityDetails.poNumber) {
            poNo = $scope.poQuantityDetails.poNumber;
        }

        var apiUrl = "purchaseOrder/viewOrDownloadFile?poNumber=" + poNo + "&fileName=" + filename;

        var wnd = $window.open(apiUrl, 'FileViewer', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');

        if (wnd) {
            var ext = filename.split('.').pop().toLowerCase();
            if (ext === 'pdf' || ext === 'jpg' || ext === 'jpeg' || ext === 'png') {
                setTimeout(function() {
                    wnd.print();
                }, 1000);
            }
        }
    };

    $scope.downloadFile = function(filepath, filename) {
        var link = document.createElement('a');
        link.href = filepath;
        link.download = filename;
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
    };

    $scope.closeViewer = function() {
        ngDialog.close();
    };
   
    
    $scope.reset=function(){
        $http.post('purchaseOrder/edit',purchaseId).success(function(result) {
            console.log(result);
            if(result.success == true){
                $scope.purchaseOrder=result.purchaseOrderBean;
            }else{
                logger.logError("Error in edit");
            }
        });
    }
    
    $scope.printPurchaseOrder = function(purchaseOrderNo){
        var url = 'purchaseOrder/print?purchaseOrderNo=' + purchaseOrderNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    //$scope.fuelType = ['FO BARGING FEE','GO BARGING FEE','Credit Note'];
    $scope.fuelType = ['Barging Fee','GO BARGING FEE','Credit Note','Miscellaneous'];
    $scope.addRowCnt = 0;
    $scope.Fo = 'N';$scope.Bo = 'N';$scope.cN = 'N';$scope.misC = 'N';
    
    $scope.addRow = function(credittables) {
        var len = credittables.length;        
        angular.forEach( credittables, function( row, index ) {
            if ( row.typeOfFuel == 'FO BARGING FEE' ) {
                $scope.Fo = 'Y';
            } else if ( row.typeOfFuel == 'GO BARGING FEE' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Barging Fee' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Credit Note' ) {
                $scope.cN = 'Y';
            } else if ( row.typeOfFuel == 'Credit Note' ) {
                $scope.misC = 'Y';
            }
        });
        if($scope.addRowCnt < 2 && ($scope.Fo == 'N' || $scope.Bo == 'N')){
           
/*            if ($scope.Fo == 'N' && !( 'FO BARGING FEE' in $scope.fuelType )) {
                $scope.fuelType.push('FO BARGING FEE');
            }if($scope.Bo == 'N' && !( 'GO BARGING FEE' in $scope.fuelType )){
                $scope.fuelType.push('GO BARGING FEE');
            }*/
            
            var table = {
                    section:'',
                    typeOfFuel:'',
                    qtyReq:0,
                    grade:'-',
                    amountUnit:'',
                    bunkerId:'',
                    qtySupplied:0,
                    marketRateDtl:0,
					bwPlattsPort : '',
                    amount:'',
                    tableAdd:'Y'
                 };
            table.siNo = len+1;
            credittables.push(table);
            $scope.addRowCnt = $scope.addRowCnt + 1;
        }
    };
    var list = [];
    $scope.removeRow = function(credittables) {
        debugger;        
        $scope.tablerow = [];
        $scope.fulerow = [];
        angular.forEach(credittables, function(row, index) {
            var check = row.section;
            console.log(index);
            if (check == undefined || check == "" || row.typeOfFuel == 'Fuel Oil' || row.typeOfFuel == 'Gas Oil') {
                $scope.tablerow.push(row);
            } else {
                    list.push(index);
/*                    if (row.typeOfFuel == 'FO BARGING FEE') {
                        $scope.Fo = 'N'; $scope.fulerow = ['GO BARGING FEE'];
                    }else if(row.typeOfFuel == 'GO BARGING FEE'){
                        $scope.Bo = 'N'; $scope.fulerow = ['FO BARGING FEE'];
                    } */
                    if($scope.addRowCnt > 0)
                         $scope.addRowCnt = $scope.addRowCnt - 1;
            }
        });
        $scope.purchaseOrder.purchaseTable = $scope.tablerow;
        //$scope.fuelType = $scope.fulerow;
    };
    
    $scope.calculateTotalAmt = function(rowObj,qtySupplied,$index,row){
        rowObj.amount = rowObj.amountUnit;
        
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        
        for(var i=0;i<table.length;i++){
            

            if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006"|| $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015"){
                $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
                totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
            }else{
                if($scope.purchaseOrder.purchaseTable[i].qtySupplied!=0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied!=""){
                    totalBunkerQty = parseFloat(totalBunkerQty) + parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied);
                    
                       $scope.purchaseOrder.purchaseTable[i].amount = (parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied) * parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit)).toFixed(3);
                    totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
                }
            }
               
            $scope.purchaseOrder.totalBunkerQty=parseFloat(totalBunkerQty);
            $scope.purchaseOrder.totalBunkerValue=parseFloat(totalBunkerValue).toFixed(3);
        
        }
    };
    
    
    $scope.setbunkerid = function(rowObj){
        if(rowObj == "FO BARGING FEE"){
            rowObj.bunkerId = "BT005";
        } else if (rowObj == "GO BARGING FEE") {
            rowObj.bunkerId = "BT006";
        } else if (rowObj == "Barging Fee") {
            rowObj.bunkerId = "BT015";
        } else if (rowObj == "Credit Note") {
            rowObj.bunkerId = "BT013";
        } else if (rowObj == "Miscellaneous") {
            rowObj.bunkerId = "BT004";
        }
    };
    
    $scope.$watch('purchaseOrder.purchaseTable.typeOfFuel',function(newValue, oldValue){
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
             if(newValue == row.typeOfFuel){
                 row.typeOfFuel = '';
             }
        });
    });
    
})
app.controller('purchaseOrderConfirmListViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    $scope.viewDisable=true;
    $scope.physicalSupplierList=[];
    $scope.purchaseOrder={
            purchaseOrderNo : '',
            vessel : '',
            vesselId : '',
            voyage : '',
            supplierDate : '',
            supplierName : '',
            totalBunkerQty : '',
            totalBunkerValue : '',
            remarks : '',
            contactPerson : '',
            port : '',
            address : '',
            telephoneNo : '',
            faxNo : '',
            supplierCode : '',
            requestNo : '',
            supplyDate : '',
            bunkerConf : '',
            physicalSupplier:'',
            nominationDate :'',
            marketRate :'',
            bndNo :'',
            purchaseTable : [],
            uploadfiles : []
    }
    
    $scope.cancel=function(){
        $state.go('app.commercial.purchaseOrder.confirmList');
    }
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
    $('.nominateddatetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
     $scope.sDays = [  {"id" : "0","text" : "0"},{"id" : "1","text" : "1"},{"id" : "2","text" : "2"},{"id" : "3","text" : "3"},{"id" : "4","text" : "4"},
                           {"id" : "5","text" : "5"},{"id" : "6","text" : "6"},{"id" : "7","text" : "7"},{"id" : "8","text" : "8"},
                           {"id" : "9","text" : "9"},{"id" : "10","text" : "10"},{"id" : "11","text" : "11"},{"id" : "12","text" : "12"},
                           {"id" : "13","text" : "13"},{"id" : "14","text" : "14"},{"id" : "15","text" : "15"},{"id" : "16","text" : "16"},
                           {"id" : "17","text" : "17"},{"id" : "18","text" : "18"},{"id" : "19","text" : "19"},{"id" : "20","text" : "20"},
                           {"id" : "21","text" : "21"},{"id" : "22","text" : "22"},{"id" : "23","text" : "23"},{"id" : "24","text" : "24"},
                           {"id" : "25","text" : "25"},{"id" : "26","text" : "26"},{"id" : "27","text" : "27"},{"id" : "28","text" : "28"},
                           {"id" : "29","text" : "29"},{"id" : "30","text" : "30"},{"id" : "31","text" : "31"},{"id" : "32","text" : "32"},
                           {"id" : "33","text" : "33"},{"id" : "34","text" : "34"},{"id" : "35","text" : "35"},{"id" : "36","text" : "36"},
                           {"id" : "37","text" : "37"},{"id" : "38","text" : "38"},{"id" : "39","text" : "39"},{"id" : "40","text" : "40"},
                           {"id" : "41","text" : "41"},{"id" : "42","text" : "42"},{"id" : "43","text" : "43"},{"id" : "44","text" : "44"},
                           {"id" : "45","text" : "45"},{"id" : "46","text" : "46"},{"id" : "47","text" : "47"},{"id" : "48","text" : "48"},
                           {"id" : "49","text" : "49"},{"id" : "50","text" : "50"},{"id" : "51","text" : "51"},{"id" : "52","text" : "52"},
                           {"id" : "53","text" : "53"},{"id" : "54","text" : "54"},{"id" : "55","text" : "55"},{"id" : "56","text" : "56"},
                           {"id" : "56","text" : "56"},{"id" : "57","text" : "57"},{"id" : "58","text" : "58"},{"id" : "59","text" : "59"},
                           {"id" : "60","text" : "60"}]; 
    
    var purchaseId = $location.search().purchaseId;
    $http.post('purchaseOrder/view',purchaseId).success(function(result) {
        console.log(result);
        if(result.success == true){
            $scope.purchaseOrder=result.purchaseOrderBean;
//            $scope.voyage($scope.purchaseOrder.vesselId);
            $scope.calculateQty();
        }else{
            logger.logError("Error in edit");
        }
    });
    
    $scope.getvoyage=function(){
        $http.get('purchaseOrder/voyageList').success(function(response) {
            if(response.success == true){
                $scope.voyageList=response.voyageList;
            }else{
                logger.logError("Error in Voyage List");
            }
        })
        
         
       
    }
    $scope.getvoyage();
    $scope.getPhysicalSupplierValues=function(){
        $http.get('purchaseOrder/getPhysicalSupplierList').success(function(response) {
            if(response.success == true){
                $scope.physicalSupplierList=response.physicalSupplierList;
                console.log("$scope.physicalSupplierList:::::::::::::::");
                console.log($scope.physicalSupplierList);              
            }else{
                logger.logError("Error in Physical Supplier List");
            }
        })
    }
    $scope.getPhysicalSupplierValues();
    /**
     * auto suggest text box for 'physicalSupplier' field
     */
    $scope.fetchSelectedPhysicalSupplier = function($model,purchaseOrder){
        if($scope.physicalSupplierList.length>0){
            angular.forEach($scope.physicalSupplierList, function(key,index){
                if ($model === key.id){
                    purchaseOrder.physicalSupplier = key.id;    
                }else{
                    purchaseOrder.physicalSupplier=$model;
                }  
            })
              
            
        }else{
            purchaseOrder.physicalSupplier=$model;
        }
        return purchaseOrder.physicalSupplier;
      }
    
    $scope.addPhysicalSupplier = function(newPhysicalSupplierValue){
        if(newPhysicalSupplierValue!="" && newPhysicalSupplierValue!=undefined && newPhysicalSupplierValue!=null){
            $http.post('purchaseOrder/addPhysicalSupplier?newPhysicalSupplier='+newPhysicalSupplierValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Physical Supplier Updated Successfully");
                    $scope.getPhysicalSupplierValues();
                    $scope.purchaseOrder.physicalSupplier=newPhysicalSupplierValue;
                }else{
                    logger.logError("Physical Supplier Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Physical Supplier..!");
        }
       
    }
    
    $scope.calculateQty=function(qtySupplied,$index,row){
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        for(var i=0;i<table.length;i++){
        if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006"|| $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }
    } else if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT013"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) - parseFloat(Math.abs($scope.purchaseOrder.purchaseTable[i].amount));
        }
    } else{
        if($scope.purchaseOrder.purchaseTable[i].qtySupplied!=0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied!=""){
            totalBunkerQty = parseFloat(totalBunkerQty) + parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied);
            
               $scope.purchaseOrder.purchaseTable[i].amount = (parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied) * parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit)).toFixed(3);
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }else{
            $scope.purchaseOrder.purchaseTable[i].amount=0;
        }  
    }
       
    $scope.purchaseOrder.totalBunkerQty=parseFloat(totalBunkerQty);
    $scope.purchaseOrder.totalBunkerValue=parseFloat(totalBunkerValue).toFixed(3);
        }
         
    }
    
    $scope.update=function(purchaseOrderForm,purchaseOrder){
        debugger;
        var nomEmpty, supEmpty;
        $scope.purchaseOrder.nominationDate = $('#nominationDate').val();
        $scope.purchaseOrder.supplierDate = $('#supplierDate').val();
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
            if (row.typeOfFuel == 'FO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)) {
                row.bunkerId = "BT005";
            }else if(row.typeOfFuel == 'GO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT006';
            } else if(row.typeOfFuel == 'Barging Fee' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT015';
            }         
            if (row.qtyNominated == null || row.qtyNominated == '' || row.qtyNominated == undefined || row.qtyNominated == 0 || row.qtyNominated < 0) {
                nomEmpty = false;
            } else {
                nomEmpty = true;
            }
            if (row.qtySupplied == null || row.qtySupplied == '' || row.qtySupplied == undefined || row.qtySupplied == 0 || row.qtySupplied < 0) {
                supEmpty = false;
            } else {
                supEmpty = true;
            }
        });
        console.log($scope.purchaseOrder);
        if (!nomEmpty) {
            logger.logError("Please check Nomination Quantity it is zero!");            
        } else if (!supEmpty) {
            logger.logError("Please check Delivered Quantity it is zero!");
        } else if(nomEmpty && supEmpty){
            $http.post('purchaseOrder/update',$scope.purchaseOrder).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Purchase Order Updated Successfully");
                    $scope.cancel();
                }else{
                    logger.logError("Error in Voyage List");
                }
            })
        } else{
            logger.logError("Error in updation");
        }
    }
    
    $scope.reset=function(){
        $http.post('purchaseOrder/edit',purchaseId).success(function(result) {
            console.log(result);
            if(result.success == true){
                $scope.purchaseOrder=result.purchaseOrderBean;
            }else{
                logger.logError("Error in edit");
            }
        });
    }
    
    $scope.viewAndDownloadFile = function(filepath, filename) {
        var poNo = "";
        if ($scope.purchaseOrder && $scope.purchaseOrder.purchaseOrderNo) {
            poNo = $scope.purchaseOrder.purchaseOrderNo;
        } 
        var apiUrl = "purchaseOrder/viewOrDownloadFile?poNumber=" + poNo + "&fileName=" + filename;
        var wnd = $window.open(apiUrl, 'FileViewer', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');

        if (wnd) {
            var ext = filename.split('.').pop().toLowerCase();
            if (ext === 'pdf' || ext === 'jpg' || ext === 'jpeg' || ext === 'png') {
                setTimeout(function() {
                    wnd.print();
                }, 1000);
            }
        }
    };

    $scope.downloadFile = function(filepath, filename) {
        var link = document.createElement('a');
        link.href = filepath;
        link.download = filename;
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
    };
    
    $scope.printPurchaseOrder = function(purchaseOrderNo){
        var url = 'purchaseOrder/print?purchaseOrderNo=' + purchaseOrderNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    //$scope.fuelType = ['FO BARGING FEE','GO BARGING FEE','Credit Note'];
    $scope.fuelType = ['Barging Fee','GO BARGING FEE','Credit Note','Miscellaneous'];
    $scope.addRowCnt = 0;
    $scope.Fo = 'N';$scope.Bo = 'N';$scope.cN = 'N';$scope.misC = 'N';
    
    $scope.addRow = function(credittables) {
        var len = credittables.length;        
        angular.forEach( credittables, function( row, index ) {
            if ( row.typeOfFuel == 'FO BARGING FEE' ) {
                $scope.Fo = 'Y';
            } else if ( row.typeOfFuel == 'GO BARGING FEE' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Barging Fee' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Credit Note' ) {
                $scope.cN = 'Y';
            } else if ( row.typeOfFuel == 'Credit Note' ) {
                $scope.misC = 'Y';
            }
        });
        if($scope.addRowCnt < 2 && ($scope.Fo == 'N' || $scope.Bo == 'N')){
           
/*            if ($scope.Fo == 'N' && !( 'FO BARGING FEE' in $scope.fuelType )) {
                $scope.fuelType.push('FO BARGING FEE');
            }if($scope.Bo == 'N' && !( 'GO BARGING FEE' in $scope.fuelType )){
                $scope.fuelType.push('GO BARGING FEE');
            }*/
            
            var table = {
                    section:'',
                    typeOfFuel:'',
                    qtyReq:0,
                    grade:'-',
                    amountUnit:'',
                    bunkerId:'',
                    qtySupplied:0,
                    marketRateDtl:0,
					bwPlattsPort : '',
                    amount:'',
                    tableAdd:'Y'
                 };
            table.siNo = len+1;
            credittables.push(table);
            $scope.addRowCnt = $scope.addRowCnt + 1;
        }
    };
    var list = [];
    $scope.removeRow = function(credittables) {
        debugger;        
        $scope.tablerow = [];
        $scope.fulerow = [];
        angular.forEach(credittables, function(row, index) {
            var check = row.section;
            console.log(index);
            if (check == undefined || check == "" || row.typeOfFuel == 'Fuel Oil' || row.typeOfFuel == 'Gas Oil') {
                $scope.tablerow.push(row);
            } else {
                    list.push(index);
/*                    if (row.typeOfFuel == 'FO BARGING FEE') {
                        $scope.Fo = 'N'; $scope.fulerow = ['GO BARGING FEE'];
                    }else if(row.typeOfFuel == 'GO BARGING FEE'){
                        $scope.Bo = 'N'; $scope.fulerow = ['FO BARGING FEE'];
                    } */
                    if($scope.addRowCnt > 0)
                         $scope.addRowCnt = $scope.addRowCnt - 1;
            }
        });
        $scope.purchaseOrder.purchaseTable = $scope.tablerow;
        //$scope.fuelType = $scope.fulerow;
    };
    
    $scope.calculateTotalAmt = function(rowObj,qtySupplied,$index,row){
        rowObj.amount = rowObj.amountUnit;
        
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        
        for(var i=0;i<table.length;i++){
            

            if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006"|| $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015"){
                $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
                totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
            }else{
                if($scope.purchaseOrder.purchaseTable[i].qtySupplied!=0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied!=""){
                    totalBunkerQty = parseFloat(totalBunkerQty) + parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied);
                    
                       $scope.purchaseOrder.purchaseTable[i].amount = (parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied) * parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit)).toFixed(3);
                    totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
                }
            }
               
            $scope.purchaseOrder.totalBunkerQty=parseFloat(totalBunkerQty);
            $scope.purchaseOrder.totalBunkerValue=parseFloat(totalBunkerValue).toFixed(3);
        
        }
    };
    
    
    $scope.setbunkerid = function(rowObj){
        if(rowObj == "FO BARGING FEE"){
            rowObj.bunkerId = "BT005";
        } else if (rowObj == "GO BARGING FEE") {
            rowObj.bunkerId = "BT006";
        } else if (rowObj == "Barging Fee") {
            rowObj.bunkerId = "BT015";
        } else if (rowObj == "Credit Note") {
            rowObj.bunkerId = "BT013";
        } else if (rowObj == "Miscellaneous") {
            rowObj.bunkerId = "BT004";
        }
    };
    
    $scope.$watch('purchaseOrder.purchaseTable.typeOfFuel',function(newValue, oldValue){
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
             if(newValue == row.typeOfFuel){
                 row.typeOfFuel = '';
             }
        });
    });
    
})