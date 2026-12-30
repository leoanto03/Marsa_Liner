
app.controller('BunkerRateCntrlAdd', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window, $state, sharedProperties, validationService, toaster,$filter,$timeout) {
    
    
    $scope.supplierList = [];
    $scope.bunkerList = [];
    $scope.voyageList = [];
    $scope.vesselList = [];
    $scope.isDraftorApprove=false;
    $scope.BunkerRateData = {
        supplierName : '',  bunkerRequestNo : '', qdate : '', fueloil : '', gasoil : '',
        miscellaneous : '',  remarks : '', bargingFee : '', fobarging : '', gobarging : '', fo_radio : 'PMT',
        go_radio : 'PMT', vendorCode : '', vendorCurrCode : '', vendorExgRate : '',  attachment : '',
        vesselCode:'', vesselName:'', voyage:'', pol :'',supplyDate :'', supplyToDate :'',voyageNo :'',vesselId :'',sectorId :'',multiQuote :false,
        discount: '',
        discountamount: '',
        taxamount: '',
        totalamount: '',
        grandtotalamount: '',
        attachment1: '',
        selectedQuoteCount: '', // This will hold the selected number of quotes
        files : [],
        quotes: [],quotesfiles:[]
        
    }
    

    
    /**
     * datepicker
     */
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false,
    });
    
    /**
     * get Current Date
     */
    $scope.getCurrentDate = function() {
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
        $scope.BunkerRateData.qdate = today;
    }
    
    $scope.$watch('BunkerRateData.selectedQuoteCount', function(newVal, oldVal) {
        if (newVal !== oldVal) {
            const count = parseInt(newVal) || 0;
            const currentQuotesLength = $scope.BunkerRateData.quotes.length;

            if (count > currentQuotesLength) {
                // Add new quote objects if the count increases
                for (let i = currentQuotesLength; i < count; i++) {
                    $scope.BunkerRateData.quotes.push(createNewQuote());
                }
            } else if (count < currentQuotesLength) {
                // Remove quote objects if the count decreases
                $scope.BunkerRateData.quotes.splice(count);
            }
            // If count is 0, clear the array
            if (count === 0) {
                $scope.BunkerRateData.quotes = [];
            }
        }
    });
    
    
    function createNewQuote() {
        return {
            supplierName: '',
            fueloil: '',
            gasoil: '',
            fuelOilVls: '',
            lsMgo: '',
            fuelOilUls: '',
            miscellaneous: '',
            bargingFee: '',
            fobarging: '',
            fo_radio: 'PMT',
            gobarging: '',
            go_radio: 'PMT',
            remarks: '',
            discount: '',
            discountamount: '',
            files:[],
            taxamount: '',
            totalamount: '',
            grandtotalamount: '',
            attachment1: '',
            vendorCode: '',
            vendorCurrCode: '',
            vendorExgRate: '',
            	quotationId:''
        };
    }
    
    $scope.getCurrentDate();

    /**
     * upload
     */
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    
    $scope.files=[];
    $scope.BunkerRateData.files=[];
    $scope.adduploadfiles=function(){
        var obj =[]

		// Ensure a file is selected before validating
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
			return;
		}

		// Client-side file format & size validation (aligned with Purchase Order)
		// allowedExtensions kept in sync with BunkerRateController.saveuploadfile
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

		obj = $filter('filter')($scope.BunkerRateData.files, {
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
							$scope.files.push($scope.excelfile);
							if ($scope.BunkerRateData.files == undefined || $scope.BunkerRateData.files == null || $scope.BunkerRateData.files == '') {
								$scope.BunkerRateData.files = [];
							}
							$scope.BunkerRateData.files.push({
								filename: $scope.excelfile.name,
								filepath: '', quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

    }
    

 // 1. Capture the file when selected
    $scope.tempFiles = {};

    $scope.uploadDtlFile = function (element, qIndex) {
        qIndex = parseInt(qIndex, 10);

        $scope.$apply(function () {
            $scope.tempFiles[qIndex] = element.files[0];
        });
    };
 // 2. Push the file into the specific quote's file array
 $scope.adduploadDtlfiles = function(qIndex) {
     var selectedFile = $scope.tempFiles[qIndex];

     if (selectedFile) {
         // Ensure the files array exists in this specific quote object
         if (!$scope.BunkerRateData.quotes[qIndex].files) {
             $scope.BunkerRateData.quotes[qIndex].files = [];
         }

      
         $scope.BunkerRateData.quotes[qIndex].files.push({
        	    filename: selectedFile.name,
        	    filepath: 'uploads/bunker',
        	    file: selectedFile,   // keep reference
        	    quotation: ''
        	});
         
         
         
         // Clear temp storage and input
         $scope.tempFiles[qIndex] = null;
         $("#fileUpload_" + qIndex).val('');
     } else {
         alert("Please select a file for this specific row.");
     }
 };

 // 3. Delete from the exact place
 $scope.deleteuploadfiles = function(qIndex, fIndex) {
     $scope.BunkerRateData.quotes[qIndex].files.splice(fIndex, 1);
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
    
    $scope.deleteuploadfiles=function(filename){
        $scope.tempfiles=[];
        $scope.tempfilename=[];
        angular.forEach($scope.files, function(row, index) {
            if(filename != row.name){
                $scope.tempfiles.push(row);
            }
            
        });
        
        angular.forEach($scope.BunkerRateData.files, function(row, index) {
            if(filename != row.filename){
                $scope.tempfilename.push(row);
            }
            
        });
        $scope.files=$scope.tempfiles;
        $scope.BunkerRateData.files=$scope.tempfilename;
        
    }
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    
    $rootScope.uploaquotesdFile = function(element) {
        $scope.quotesexcelfile = element.files[0];
    }
    
    $scope.quotesfiles=[];
    $scope.BunkerRateData.quotesfiles=[];
    $scope.adduploadquotesfiles=function(){
        var obj =[]
        
		if ($scope.checkundefined($scope.quotesexcelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.BunkerRateData.quotesfiles, {
				filename: $scope.quotesexcelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.quotesexcelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.quotesexcelfile);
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
							$scope.files.push($scope.quotesexcelfile);
							if ($scope.BunkerRateData.quotesfiles == undefined || $scope.BunkerRateData.quotesfiles == null || $scope.BunkerRateData.quotesfiles == '') {
								$scope.BunkerRateData.quotesfiles = [];
							}
							$scope.BunkerRateData.quotesfiles.push({
								filename: $scope.quotesexcelfile.name,
								filepath: '', quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

    }

    
    
    /**
     * dropdown functionality *******************************************
     */
    $http.get('bunkerRate/getSupplierName').success(function(data) {
        $scope.supplierList = data.supplierName;
    });

    $http.get('bunkerRate/getBunkerList').success(function(data) {
        $scope.bunkerList = data.bunkerRequest;
    });

    
    $scope.getDropdownvalue = function() {
        console.log( $('#form_code_id').val())

         $http.get('booking/summary/vessel?formCode='+ 'F0127').success(function(data) {
             console.log("**************")
             console.log(data)
             $scope.vesselList = data.vesselList;   
         });
    };
    $scope.getDropdownvalue();
    
    $scope.$watch('BunkerRateData.vesselId', function(newValue, oldValue) {
        $scope.voyageList = [];
        if(newValue != ''){
            
            $scope.onChangeVessel($scope.BunkerRateData.vesselId);
         
        }
    });
    
    $scope.onChangeVessel = function(vesselId) {
        alert(vesselId)
        $http.post('booking/summary/voyage', vesselId).success(function(data) {
        
           $scope.voyageList = data.voyageList;
           
      
        });
    };   
    
    $scope.onQuoteChange = function () {
        $scope.BunkerRateData.bunkerRequestNo = null;
    };
    
    
    $scope.cancelb = function() {
        $state.go("app.commercial.bunkerRate.list");
    }

    /**
     * save functionality 
     */
    $scope.save = function(BunkerRateDataForm, BunkerRateData, BunkerRateDataValidateData) {
        $('#save_bunker').attr('disabled', true);
        console.log("BunkerRateDataForm");
        console.log(BunkerRateDataForm);

        let conditionSupplier = false;

        // Check if the main supplierName is filled (if applicable for the base quote)
        // Assuming BunkerRateData.supplierName is for the primary/non-dynamic quote if it exists
        if (BunkerRateData.supplierName && BunkerRateData.supplierName.trim() !== '') {
            conditionSupplier = true;
        }

        // Iterate through the dynamic quotes array to check for supplierName
        for (let i = 0; i < BunkerRateData.quotes.length; i++) {
            const quote = BunkerRateData.quotes[i];
            if (quote.supplierName && quote.supplierName.trim() !== '') {
                conditionSupplier = true;
                break; // Found at least one supplier, no need to check further
            }
        }

        if (new validationService().checkFormValidity(BunkerRateDataForm)) {
            if (conditionSupplier) {
                $scope.submitted = true; // Corrected: use single '=' for assignment
                /* if(!BunkerRateDataValidateData.isEdit){ */
                var addData = angular.copy(BunkerRateData); // Use angular.copy to avoid modifying the original scope object
                //$scope.BunkerRateData.qdate = $("#bunkerDate").val(); // If qdate is part of BunkerRateData, this is fine. If it's specific to a quote, it needs to be in the quote object.
                console.log("addData");
                console.log(addData);
                
                var allowedExtensions = /\.(pdf|xlsx|xls|png|jpg|jpeg|msg|eml)$/i;
				for (var i = 0; i < $scope.files.length; i++) {
                    var files = $scope.files[i];
					if (!files.existing && !allowedExtensions.test(files.name)) {
						$scope.files = [];
						$scope.BunkerRateData.fileList = [];
                        logger.logError("Invalid file format: " + files.name +
                            ". Allowed formats: PDF, XLSX, XLS, PNG, JPG, JPEG, MSG, EML");
                        $('#save_bunker').attr('disabled', false);
                        return; // ❌ break out of update function completely
                    }
                }
                

                $http.post('bunkerRate/add', addData).success(function(result) {
                    if (result.success == true) {
                        $('#save_bunker').attr('disabled', false);
                        logger.logSuccess("Details Saved Sucessfully");
                      

                    	
        				angular.forEach($scope.files, function(files, index) {
        					var frmData = new FormData();
        					frmData.append("file", files);
        					//frmData.append("bunkerReqNo", result.bunkerRate.bunkerRequestNo	);
        					frmData.append("bunkerCode", $scope.BunkerRateData.bunkerRequestNo);
        					$.ajax({
        						type: "POST",
        						url: "bunkerRate/saveuploadfile",
        						data: frmData,
        						contentType: false,
        						processData: false,
        						success: function(result) {
        							logger.logSuccess("File Uploaded Sucessfully!");
        							$location.path("/bunkerQuote/list");
        						}
        					});
        				});
        				
//        				angular.forEach($scope.BunkerRateData.quotes, function(quote, quoteIndex) {
//
//        				    var quotationNo = result.bunkerRate.quotes[quoteIndex].quotationId;   // backend-generated ID
//        				    var files = quote.files;         // array of files for THIS quote
//
//        				    if (!files || files.length === 0) {
//        				        return; // no files for this quote
//        				    }
//
//        				    // SECOND LOOP — files inside one quote
//        				    angular.forEach(files, function(file, fileIndex) {
//
//        				        var frmData = new FormData();
//        				        frmData.append("file", file);
//        				        frmData.append("bunkerCode", quotationNo);
//
//        				        $.ajax({
//        				            type: "POST",
//        				            url: "bunkerRate/saveuploadfile",
//        				            data: frmData,
//        				            contentType: false,
//        				            processData: false,
//        				            success: function () {
//        				                console.log(
//        				                  "Uploaded file " + fileIndex +
//        				                  " for quote " + quoteIndex +
//        				                  " (quotationNo=" + quotationNo + ")"
//        				                );
//        				            }
//        				        });
//
//        				    });
//
//        				});
        				
        				
        				angular.forEach($scope.BunkerRateData.quotes, function (quote, quoteIndex) {

        				    var quotationNo = result.bunkerRate.quotes[quoteIndex].quotationId;
        				    var files = quote.files;

        				    if (!files || files.length === 0) return;

        				    angular.forEach(files, function (fileObj, fileIndex) {

        				        // HARD GUARD — prevents silent multipart failure
        				        if (!fileObj.file || !(fileObj.file instanceof File)) {
        				            console.error("Invalid file at quote", quoteIndex, fileIndex, fileObj);
        				            return;
        				        }

        				        var frmData = new FormData();
        				        frmData.append("file", fileObj.file);   // 🔥 THIS FIXES IT
        				        frmData.append("bunkerCode", quotationNo);

        				        $.ajax({
        				            type: "POST",
        				            url: "bunkerRate/saveuploadfile",
        				            data: frmData,
        				            contentType: false,
        				            processData: false,
        				            success: function () {
        				                console.log(
        				                    "Uploaded file " + fileIndex +
        				                    " for quote " + quoteIndex +
        				                    " (quotationNo=" + quotationNo + ")"
        				                );
        				            },
        				            error: function (e) {
        				                console.error("Upload failed", e);
        				            }
        				        });

        				    });
        				});

        				
        				logger.logSuccess("Updated Sucessfully");
                        $scope.cancelb();
                    
                    } else {
                        $('#save_bunker').attr('disabled', false);
                        logger.logError("Error while Saving");
                    }
                }).error(function(result) {
                    $('#save_bunker').attr('disabled', false);
                    logger.logError("An error occurred during save operation."); // Added a generic error message
                });
            } else {
                logger.logError("Please select at least one Supplier");
                $('#save_bunker').attr('disabled', false); // Re-enable button on validation error
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(BunkerRateDataForm.$validationSummary), 100000, 'trustedHtml');
            $('#save_bunker').attr('disabled', false); // Re-enable button on form validity error
        }
    };


    $scope.barging = function(BunkerRateData) {
        var bunkerReqNo = BunkerRateData.bunkerRequestNo;

        if (!bunkerReqNo) { // Simplified check for empty/null/undefined
            logger.logError("Please select the Bunker No");
            return; // Exit the function early
        }

        // Always fetch the barging fuel types
        $http.post('bunkerRate/getBargingFuelType', bunkerReqNo).success(function(response) {
            if (response.bargingFuelTypeBean) {
                const fuelType = response.bargingFuelTypeBean.fuelType;
                const gasType = response.bargingFuelTypeBean.gasType;

                if (BunkerRateData.multiQuote) {
                    
                    angular.forEach(BunkerRateData.quotes, function(quote, index) {
                        quote.fobarging_id = fuelType; // Update property on the specific quote object
                        quote.gobarging_id = gasType;   // Update property on the specific quote object
                        quote.fo_radio = 'PMT'; // Reset radio for this quote
                        quote.go_radio = 'PMT'; // Reset radio for this quote
                        quote.fobarging = ''; // Clear value for this quote
                        quote.gobarging = ''; // Clear value for this quote
                    });
                } else {
                    
                    $scope.fobarging_id = fuelType; 
                    $scope.gobarging_id = gasType; 
                    $scope.BunkerRateData.fo_radio = 'PMT';
                    $scope.BunkerRateData.go_radio = 'PMT';
                    $scope.BunkerRateData.fobarging = '';
                    $scope.BunkerRateData.gobarging = '';
                }
            } else {
                logger.logError("Barging fuel type data not found in response.");
            }
        }).error(function(error) {
            logger.logError("Error fetching barging fuel types: " + (error.message || "Unknown error"));
        });
    };
    

    /**
     * get Bunker Request Details from the selection of bunkerRequestNo
     */

    $scope.$watch('BunkerRateData.bunkerRequestNo', function(newvalue, oldvalue) {
        if (newvalue != "" && newvalue!=undefined && newvalue!=null) {
            $scope.fobarging_id = false;
            $scope.gobarging_id = false;
           
            $http.get('bunkerRate/getBunkerRequestDetails?bunkerRequestNo='+newvalue).success(function(data) {
                console.log(data);
                $scope.BunkerRateData.vesselCode=data.vesselCode;
                $scope.BunkerRateData.vesselName=data.vesselName;
                $scope.BunkerRateData.voyage=data.voyage;
                $scope.BunkerRateData.supplyDate=data.supplyDate;
                $scope.BunkerRateData.supplyToDate=data.supplyToDate;
                $scope.BunkerRateData.pol=data.pol;

//                $scope.BunkerRateData.fueloilReq = data.fueloilReq;
//                $scope.BunkerRateData.gasoilReq = data.gasoilReq;
//                $scope.BunkerRateData.lsMgoReq = data.lsMgoReq;
//                $scope.BunkerRateData.fuelOilVlsReq = data.fuelOilVlsReq;
//                $scope.BunkerRateData.fuelOilUlsReq = data.fuelOilUlsReq;
                
                angular.forEach($scope.BunkerRateData.quotes, function(quote) {
                    quote.fueloilReq = data.fueloilReq;
                    quote.gasoilReq = data.gasoilReq;
                    quote.lsMgoReq = data.lsMgoReq;
                    quote.fuelOilVlsReq = data.fuelOilVlsReq;
                    quote.fuelOilUlsReq = data.fuelOilUlsReq;
                });
                
            });
        }else{
            $scope.BunkerRateData.vesselCode='';
            $scope.BunkerRateData.vesselName='';
            $scope.BunkerRateData.voyage='';   
            
            angular.forEach($scope.BunkerRateData.quotes, function(quote) {
                quote.fueloilReq = '';
                quote.gasoilReq = '';
                quote.lsMgoReq = '';
                quote.fuelOilVlsReq = '';
                quote.fuelOilUlsReq = '';
            });
        }
    })
    
    
//    $scope.initSelectivity = function (quote,index) {
//
//    setTimeout(function () {
//        var el = $('#supplierCode' + index);
//
//        el.off('change.selectivity'); // prevent duplicate binding
//
//        el.on('change.selectivity', function () {
//            $scope.$apply(function () {
//                $scope.onChangeSupplierName(quote, index);
//            });
//        });
//
//    }, 0);
//};
    
    $scope.initSelectivity = function (quote, index) {

    $timeout(function () {
        var el = $('#supplierCode' + index);

        el.off('change.selectivity');

        el.on('change.selectivity', function () {
            $scope.$applyAsync(function () {
                $scope.onChangeSupplierName(quote, index);
            });
        });

        // 🔴 IMPORTANT: force initial sync if value already exists
        if (quote && quote.supplierName) {
            $scope.onChangeSupplierName(quote, index);
        }

    }, 0);
};


    /**
     * supplier on change.............
     */
   // This function will be called when a supplier name changes for a specific quote
$scope.onChangeSupplierName = function(quote,index) {
    // Ensure the quote object and its supplierName property exist
    if (quote && quote.supplierName && quote.supplierName.trim() !== '') {
        $http.get('bunkerRate/onChangeSuppName?supplierName=' + quote.supplierName)
            .success(function(result) {
                if (result) {
                    quote.vendorCode = result.vendorCode;
                    quote.vendorCurrCode = result.vendorCurrCode;
                    quote.vendorExgRate = result.vendorExgRate;
                } else {
                    logger.logError("Details not added for supplier: " + quote.supplierName);
                    // Optionally clear the vendor details if no result
                    quote.vendorCode = '';
                    quote.vendorCurrCode = '';
                    quote.vendorExgRate = '';
                }
            })
            .error(function(error) {
                logger.logError("Error fetching supplier details for " + quote.supplierName + ": " + (error.message || "Unknown error"));
                // Optionally clear the vendor details on API error
                quote.vendorCode = '';
                quote.vendorCurrCode = '';
                quote.vendorExgRate = '';
            });
    } else if (quote) {
        // If supplierName is cleared, clear associated vendor details
        quote.vendorCode = '';
        quote.vendorCurrCode = '';
        quote.vendorExgRate = '';
    }
};
        $('#save_bunker').attr('disabled', false);
        

        $scope.reset =function(){
            $scope.BunkerRateData.supplierName = '';
            $scope.BunkerRateData.bunkerRequestNo = ''; 
            $scope.BunkerRateData.qdate = ''; 
            $scope.BunkerRateData.fueloil = ''; 
            $scope.BunkerRateData.gasoil = '';
            $scope.BunkerRateData.miscellaneous = '';  
            $scope.BunkerRateData.remarks = ''; 
			$scope.BunkerRateData.bargingFee ='',
            $scope.BunkerRateData.fobarging = ''; 
            $scope.BunkerRateData.gobarging = ''; 
            $scope.BunkerRateData.fo_radio = 'PMT';
            $scope.BunkerRateData.go_radio = 'PMT';
            $scope.BunkerRateData.vendorCode = ''; 
            $scope.BunkerRateData.vendorCurrCode = ''; 
            $scope.BunkerRateData.vendorExgRate = '';  
            $scope.BunkerRateData.attachment = '';
            $scope.BunkerRateData.vesselCode = ''; 
            $scope.BunkerRateData.vesselName = ''; 
            $scope.BunkerRateData.voyage = ''; 
            $scope.BunkerRateData.pol = ''; 
            $scope.BunkerRateData.supplyDate = ''; 
            $scope.BunkerRateData.supplyToDate = ''; 
            $scope.BunkerRateData.voyageNo = ''; 
            $scope.BunkerRateData.vesselId = ''; 
            $scope.BunkerRateData.sectorId = ''; 
            $scope.BunkerRateData.multiQuote = false;
            $scope.BunkerRateData.supplierNameQ1 = ''; 
            $scope.BunkerRateData.fueloilQ1 = ''; 
            $scope.BunkerRateData.gasoilQ1 = ''; 
            $scope.BunkerRateData.fuelOilVlsQ1 = ''; 
            $scope.BunkerRateData.lsMgoQ1 =''; 
            $scope.BunkerRateData.miscellaneousQ1 =''; 
            $scope.BunkerRateData.bargingFeeQ1 =''; 
            $scope.BunkerRateData.fobargingQ1 =''; 
            $scope.BunkerRateData.fo_radioQ1 = 'PMT'; 
            $scope.BunkerRateData.gobargingQ1 =''; 
            $scope.BunkerRateData.go_radioQ1 = 'PMT';
            $scope.BunkerRateData.emarksQ1 = '';
            $scope.BunkerRateData.supplierNameQ2 = ''; 
            $scope.BunkerRateData.fueloilQ2 = ''; 
            $scope.BunkerRateData.gasoilQ2 = ''; 
            $scope.BunkerRateData.fuelOilVlsQ2 = ''; 
            $scope.BunkerRateData.lsMgoQ2 =''; 
            $scope.BunkerRateData.miscellaneousQ2 ='';  
            $scope.BunkerRateData.bargingFeeQ2 ='';
            $scope.BunkerRateData.fobargingQ2 =''; 
            $scope.BunkerRateData.fo_radioQ2 = 'PMT'; 
            $scope.BunkerRateData.gobargingQ2 ='';
            $scope.BunkerRateData.go_radioQ2 = 'PMT';
            $scope.BunkerRateData.remarksQ2 = '';
            $scope.BunkerRateData.supplierNameQ3 = ''; 
            $scope.BunkerRateData.fueloilQ3 = ''; 
            $scope.BunkerRateData.gasoilQ3 = ''; 
            $scope.BunkerRateData.fuelOilVlsQ3 =''; 
            $scope.BunkerRateData.lsMgoQ3 =''; 
            $scope.BunkerRateData.miscellaneousQ3 =''; 
            $scope.BunkerRateData.bargingFeeQ3 =''; 
            $scope.BunkerRateData.fobargingQ3 =''; 
            $scope.BunkerRateData.fo_radioQ3 = 'PMT'; 
            $scope.BunkerRateData.gobargingQ3 =''; 
            $scope.BunkerRateData.go_radioQ3 = 'PMT';
            $scope.BunkerRateData.remarksQ3 = '';
            $scope.BunkerRateData.supplierNameQ4 = ''; 
            $scope.BunkerRateData.fueloilQ4 = ''; 
            $scope.BunkerRateData.gasoilQ4 = ''; 
            $scope.BunkerRateData.fuelOilVlsQ4 =''; 
            $scope.BunkerRateData.lsMgoQ4 =''; 
            $scope.BunkerRateData.miscellaneousQ4 ='';  
            $scope.BunkerRateData.bargingFeeQ4 ='';
            $scope.BunkerRateData.fobargingQ4 =''; 
            $scope.BunkerRateData.fo_radioQ4 = 'PMT'; 
            $scope.BunkerRateData.gobargingQ4 =''; 
            $scope.BunkerRateData.go_radioQ4 = 'PMT';
            $scope.BunkerRateData.remarksQ4 = '';
            
            $scope.BunkerRateData.supplierNameQ5 = ''; 
            $scope.BunkerRateData.fueloilQ5 = ''; 
            $scope.BunkerRateData.gasoilQ5 = ''; 
            $scope.BunkerRateData.fuelOilVlsQ5 =''; 
            $scope.BunkerRateData.lsMgoQ5 =''; 
            $scope.BunkerRateData.miscellaneousQ5 ='';  
            $scope.BunkerRateData.bargingFeeQ5 ='';
            $scope.BunkerRateData.fobargingQ5 =''; 
            $scope.BunkerRateData.fo_radioQ5 = 'PMT'; 
            $scope.BunkerRateData.gobargingQ5 =''; 
            $scope.BunkerRateData.go_radioQ5 = 'PMT';
            $scope.BunkerRateData.remarksQ5 = '';
            
            $scope.BunkerRateData.supplierNameQ6 = ''; 
            $scope.BunkerRateData.fueloilQ6 = ''; 
            $scope.BunkerRateData.gasoilQ6 = ''; 
            $scope.BunkerRateData.fuelOilVlsQ6 =''; 
            $scope.BunkerRateData.lsMgoQ6 =''; 
            $scope.BunkerRateData.miscellaneousQ6 ='';  
            $scope.BunkerRateData.bargingFeeQ6 ='';
            $scope.BunkerRateData.fobargingQ6 =''; 
            $scope.BunkerRateData.fo_radioQ6 = 'PMT'; 
            $scope.BunkerRateData.gobargingQ6 =''; 
            $scope.BunkerRateData.go_radioQ6 = 'PMT';
            $scope.BunkerRateData.remarksQ6 = '';
            
            $scope.BunkerRateData.supplierNameQ7 = ''; 
            $scope.BunkerRateData.fueloilQ7 = ''; 
            $scope.BunkerRateData.gasoilQ7 = ''; 
            $scope.BunkerRateData.fuelOilVlsQ7 =''; 
            $scope.BunkerRateData.lsMgoQ7 =''; 
            $scope.BunkerRateData.miscellaneousQ7 ='';  
            $scope.BunkerRateData.bargingFeeQ7 ='';
            $scope.BunkerRateData.fobargingQ7 =''; 
            $scope.BunkerRateData.fo_radioQ7 = 'PMT'; 
            $scope.BunkerRateData.gobargingQ7 =''; 
            $scope.BunkerRateData.go_radioQ7 = 'PMT';
            $scope.BunkerRateData.remarksQ7 = '';
            
            $scope.BunkerRateData.supplierNameQ8 = ''; 
            $scope.BunkerRateData.fueloilQ8 = ''; 
            $scope.BunkerRateData.gasoilQ8 = ''; 
            $scope.BunkerRateData.fuelOilVlsQ8 =''; 
            $scope.BunkerRateData.lsMgoQ8 =''; 
            $scope.BunkerRateData.miscellaneousQ8 ='';  
            $scope.BunkerRateData.bargingFeeQ8 ='';
            $scope.BunkerRateData.fobargingQ8 =''; 
            $scope.BunkerRateData.fo_radioQ8 = 'PMT'; 
            $scope.BunkerRateData.gobargingQ8 =''; 
            $scope.BunkerRateData.go_radioQ8 = 'PMT';
            $scope.BunkerRateData.remarksQ8 = '';

            $scope.BunkerRateData.fueloilReq = ''; 
            $scope.BunkerRateData.gasoilReq = '';
			$scope.BunkerRateData.fuelOilVlsReq = '';
			$scope.BunkerRateData.fuelOilUlsReq = '';
			$scope.BunkerRateData.lsMgoReq = '';
           }
        
        
        $scope.calculateTotal = function(data, type) {
            // 1. Fixed Sub-Total (Sum of rates + fees + misc)
        	var fuelHS   = (parseFloat(data.fueloil) || 0)    * (parseFloat(data.fueloilReq) || 0);
            var gasOil   = (parseFloat(data.gasoil) || 0)     * (parseFloat(data.gasoilReq) || 0);
            var fuelVLS  = (parseFloat(data.fuelOilVls) || 0) * (parseFloat(data.fuelOilVlsReq) || 0);
            var lsMgo    = (parseFloat(data.lsMgo) || 0)      * (parseFloat(data.lsMgoReq) || 0);
            var fuelULS  = (parseFloat(data.fuelOilUls) || 0) * (parseFloat(data.fuelOilUlsReq) || 0);
   		    
   		    
   		    var misc     = parseFloat(data.miscellaneous) || 0;
   		    var barging  = parseFloat(data.bargingFee) || 0;
   		    var tax      = parseFloat(data.taxamount) || 0;

            // This stays as the BASE amount
            data.totalamount = (fuelHS + gasOil + fuelVLS + lsMgo + fuelULS + misc + barging + tax).toFixed(2);

            var subTotal = parseFloat(data.totalamount);
            var discountPercent = parseFloat(data.discount) || 0;
            var discountAmt     = parseFloat(data.discountamount) || 0;

            // 2. Handle Discount logic without touching data.totalamount
            if (type === 'PERCENT') {
                // User typed a percentage, calculate the amount
                data.discountamount = ((subTotal * discountPercent) / 100).toFixed(2);
            } else if (type === 'AMOUNT') {
                // User typed an amount, calculate the percentage for display
                if (subTotal > 0) {
                    data.discount = ((discountAmt / subTotal) * 100).toFixed(2);
                }
            } else {
                // Default update (e.g., when a rate changes)
                data.discountamount = ((subTotal * discountPercent) / 100).toFixed(2);
            }

            // 3. Final Result
            data.grandtotalamount = (subTotal - parseFloat(data.discountamount)).toFixed(2);
        };

})

app.controller('BunkerRateCntrlEdit', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties, validationService,toaster,$filter,$timeout) {

    $scope.locationList = [];
    
    $scope.BunkerRateData = {
        supplierName : '', bunkerRequestNo : '', qdate : '', fueloil : '', gasoil : '', miscellaneous : '',
        remarks : '', fobarging : '', gobarging : '', fo_radio : '', go_radio : '',vendorCode : '',
        vendorCurrCode : '', vendorExgRate : '', attachment : '', vesselCode:'', vesselName:'', voyage:'', 
        pol :'',supplyDate :'', supplyToDate :'',multiQuote :false,discount: '',
        discountamount: '',
        taxamount: '',
        totalamount: '',
        grandtotalamount: '',
        attachment1: '',
        selectedQuoteCount: '', // This will hold the selected number of quotes
        files : [], fileList :[],
        quotes: [],quotesfiles: []
    }

    $scope.bunkerApprove = {
        pol : '',
        surveyor : '',
        supplyDate : '',
        supplyToDate : '',
        companyLocation:''
    }

    // date picker
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false,
    });

    $scope.isEdit = true;
    $scope.viewDisable = true;
    var path = $location.url();
    var splitPath = path.split("=");
    var selectedBunkerQuotation = splitPath[splitPath.length - 1];

    
    /**
     * on change supplier 
     */
    $scope.$watch('BunkerRateData.supplierName', function(supplierName) {
        if (supplierName != '')

            $http.get('bunkerRate/onChangeSuppName?supplierName=' + supplierName).success(function(result) {
                if (result) {
                    $scope.BunkerRateData.vendorCode = result.vendorCode;
                    $scope.BunkerRateData.vendorCurrCode = result.vendorCurrCode;
                    $scope.BunkerRateData.vendorExgRate = result.vendorExgRate;

                } else {
                    logger.logError("Details not added");
                }
            }).error(function(result) {
            });

    });
    
    $scope.AttachmentBunker = function(index) {
   	 $scope.currentIndex = index;
       ngDialog.close();
       ngDialog.open({
           template : 'attachfile',
           scope : $scope
       });
   };
	
	  $rootScope.uploadAttachmentFile = function(element) {
       $scope.excelfile = element.files[0];
       console.log($scope.excelfile);
   }
	
	 $rootScope.uploadAttachment = function() {
       ngDialog.close();
       var excelfile = $scope.excelfile;
       var fileExtension = excelfile.name;
       var fName = [];
       fName = fileExtension.split(".");
       var frmData = new FormData();
       frmData.append("file", excelfile);
       $.ajax({
           type : "POST",
           url : "bunkerRate/uploadfile",
           data : frmData,
           contentType : false,
           processData : false,
           success : function(result) {
           	
           	 $scope.$apply(function () {

           	
               $scope.BunkerRateData.attachment1 = '';
               if (result.success) {
                  // $("#uploadText").val(result.text);
                   $scope.BunkerRateData.attachment1 = result.text;
                   $scope.currentIndex='';
                   logger.logSuccess("File Uploaded Successfully");
               } else {
                   logger.logError("Fail to Upload");
               }
           	 });

           }

       });
   }
    
    /**
     * get Bunker Request Details from the selection of bunkerRequestNo
     */

/*    $scope.$watch('BunkerRateData.bunkerRequestNo', function(newvalue, oldvalue) {
        if (newvalue != "" && newvalue!=undefined && newvalue!=null) {
            $scope.fobarging_id = false;
            $scope.gobarging_id = false;
            $http.get('bunkerRate/getBunkerRequestDetails?bunkerRequestNo='+newvalue).success(function(data) {
                console.log(data);
                $scope.BunkerRateData.vesselCode=data.vesselCode;
                $scope.BunkerRateData.vesselName=data.vesselName;
                console.log("edit vessel")
                console.log($scope.BunkerRateData.vesselCode)
                $scope.BunkerRateData.voyage=data.voyage;
                $scope.bunkerApprove.supplyDate=data.supplyDate;
                $scope.bunkerApprove.supplyToDate=data.supplyToDate;
                $scope.bunkerApprove.pol=data.pol;
            });
        }else{
            $scope.BunkerRateData.vesselCode='';
            $scope.BunkerRateData.vesselName='';
            $scope.BunkerRateData.voyage='';            
        }
    })*/
    
	   
     $scope.calculateTotal = function(data, type) {
         // 1. Fixed Sub-Total (Sum of rates + fees + misc)
     	var fuelHS   = (parseFloat(data.fueloil) || 0)    * (parseFloat(data.fueloilReq) || 0);
         var gasOil   = (parseFloat(data.gasoil) || 0)     * (parseFloat(data.gasoilReq) || 0);
         var fuelVLS  = (parseFloat(data.fuelOilVls) || 0) * (parseFloat(data.fuelOilVlsReq) || 0);
         var lsMgo    = (parseFloat(data.lsMgo) || 0)      * (parseFloat(data.lsMgoReq) || 0);
         var fuelULS  = (parseFloat(data.fuelOilUls) || 0) * (parseFloat(data.fuelOilUlsReq) || 0);
		    
		    
		    var misc     = parseFloat(data.miscellaneous) || 0;
		    var barging  = parseFloat(data.bargingFee) || 0;
		    var tax      = parseFloat(data.taxamount) || 0;

         // This stays as the BASE amount
         data.totalamount = (fuelHS + gasOil + fuelVLS + lsMgo + fuelULS + misc + barging + tax).toFixed(2);

         var subTotal = parseFloat(data.totalamount);
         var discountPercent = parseFloat(data.discount) || 0;
         var discountAmt     = parseFloat(data.discountamount) || 0;

         // 2. Handle Discount logic without touching data.totalamount
         if (type === 'PERCENT') {
             // User typed a percentage, calculate the amount
             data.discountamount = ((subTotal * discountPercent) / 100).toFixed(2);
         } else if (type === 'AMOUNT') {
             // User typed an amount, calculate the percentage for display
             if (subTotal > 0) {
                 data.discount = ((discountAmt / subTotal) * 100).toFixed(2);
             }
         } else {
             // Default update (e.g., when a rate changes)
             data.discountamount = ((subTotal * discountPercent) / 100).toFixed(2);
         }

         // 3. Final Result
         data.grandtotalamount = (subTotal - parseFloat(data.discountamount)).toFixed(2);
     };

    /**
     * get Dropdown List ****************
     */
    $http.get('app/commonUtility/getCompanyLocationListForBunker').success(function(datas) {
            $scope.locationList = datas;
        }).error(function(datas) {
    });
    
    $http.get('bunkerRate/getSupplierName').success(function(data) {
        $scope.supplierList = data.supplierName;
    });

    $http.get('bunkerRate/getBunkerList').success(function(data) {
        $scope.bunkerList = data.bunkerRequest;
    });

    $http.get('bunkerRate/getPolList').success(function(response) {
        $scope.polList = response.polList;
        $scope.surveyorList = response.surveyorList;
    });
    $http.get('purchaseOrder/voyageList').success(function(response) {
        if(response.success == true){
            $scope.voyageList=response.voyageList;
        }else{
            logger.logError("Error in Voyage List");
        }
    })

    $scope.barging = function(BunkerRateData) {
        var bunkerReqNo = BunkerRateData.bunkerRequestNo;
        if (bunkerReqNo != "") {
            $http.post('bunkerRate/getBargingFuelType', bunkerReqNo).success(function(response) {
                console.log("response");
                console.log(response);
                $scope.fobarging_id = response.bargingFuelTypeBean.fuelType;
                $scope.gobarging_id = response.bargingFuelTypeBean.gasType;
                $scope.BunkerRateData.fo_radio = 'PMT';
                $scope.BunkerRateData.go_radio = 'PMT';
                $scope.BunkerRateData.fobarging = '';
                $scope.BunkerRateData.gobarging = '';
            });
        } else {
            logger.logError("Please select the Bunker No");
        }
    }

    
    $scope.$watch('BunkerRateData.vesselCode', function(newValue, oldValue) {
        $scope.voyageList = [];
        if(newValue != ''){
            
            $scope.onChangeVessel($scope.BunkerRateData.vesselCode);
         
        }
    });
    
    $scope.onChangeVessel = function(vesselId) {
        $http.post('booking/summary/voyage', vesselId).success(function(data) {
        
           $scope.voyageList = data.voyageList;
           
      
        });
    };   

  /**
   * upload
   */

    $scope.fileUploadBunker = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });
    };

    $rootScope.uploadBunkerRateFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.closeBunkerRateDialog = function() {
        ngDialog.close();
    };

    $rootScope.uploadBunkerRate = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        var frmData = new FormData();
        frmData.append("file", excelfile);
        $.ajax({
            type : "POST",
            url : "bunkerRate/uploadfile",
            data : frmData,
            contentType : false,
            processData : false,
            success : function(result) {
                $scope.BunkerRateData.attachment = '';
                if (result.success) {
                    $("#uploadText").val(result.text);
                    $scope.BunkerRateData.attachment = result.text;
                    logger.logSuccess("File Uploaded Successfully");
                } else {
                    logger.logError("Fail to Upload");
                }

            }

        });
    }

    $rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}
    $scope.files = [];
	//$scope.reasonField = true;
	$scope.adduploadfiles = function() {
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.BunkerRateData.fileList, {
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
							$scope.BunkerRateData.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								dfid: ''
							});
						}, 1000);

					}
				}
			});

		}

	}
    
    
    /**
     * Edit Functionalitys
     */
    $scope.isDraftorApprove=false;
    var url = 'bunkerRate/edit?quotationId=' + selectedBunkerQuotation;

    $http.get(url).success(function(result) {
        $scope.BunkerRateData = result;
        
        if($scope.BunkerRateData.approveStatus === "Draft Approved"){
            $scope.isDraftorApprove=true;
            $scope.bunkerApprove.pol=result.pol;
            $scope.bunkerApprove.supplyDate=result.supplyDate;
            $scope.bunkerApprove.supplyToDate=result.supplyToDate;
            $scope.bunkerApprove.companyLocation=result.companyLocation;
            $scope.BunkerRateData.vesselCode=result.vesselCode;
            $scope.BunkerRateData.vesselName=result.vesselName;
            $scope.BunkerRateData.voyage=result.voyage;

			$scope.BunkerRateData.fueloilReq = result.fueloilReq;
        	$scope.BunkerRateData.gasoilReq = result.gasoilReq;
            $scope.BunkerRateData.lsMgoReq = result.lsMgoReq;
            $scope.BunkerRateData.fuelOilVlsReq = result.fuelOilVlsReq;
            $scope.BunkerRateData.fuelOilUlsReq = result.fuelOilUlsReq;
            $scope.BunkerRateData.files=$scope.BunkerRateData.files;
        }else if($scope.BunkerRateData.approveStatus === "Not Approved"){
            $scope.isDraftorApprove=false;
            $scope.bunkerApprove.pol=result.pol;
            $scope.bunkerApprove.supplyDate=result.supplyDate;
            $scope.bunkerApprove.supplyToDate=result.supplyToDate;
            $scope.bunkerApprove.companyLocation=result.companyLocation;
            $scope.BunkerRateData.files=$scope.BunkerRateData.files;

        }
        $scope.BunkerRateData.bunkerRequestNo=result.bunkerRequestNo;
        $scope.BunkerRateData.files=$scope.BunkerRateData.files;
        if ($scope.BunkerRateData.bunkerRequestNo != "") {
            if ($scope.BunkerRateData.fo_radio != "") {
                if ($scope.BunkerRateData.fo_radio == "P") {
                    $scope.fobarging_id = true;
                    $scope.BunkerRateData.fo_radio = "PMT";
                } else if ($scope.BunkerRateData.fo_radio == "L") {
                    $scope.fobarging_id = true;
                    $scope.BunkerRateData.fo_radio = "LUMSUM"
                } else {
                    $scope.fobarging_id = false;
                }
            } else {
                $scope.fobarging_id = false;
                $scope.gobarging_id = false;
            }
            if ($scope.BunkerRateData.go_radio != "") {
                if ($scope.BunkerRateData.go_radio == "P") {
                    $scope.gobarging_id = true;
                    $scope.BunkerRateData.go_radio = "PMT";
                } else if ($scope.BunkerRateData.go_radio == "L") {
                    $scope.gobarging_id = true;
                    $scope.BunkerRateData.go_radio = "LUMSUM";
                } else {
                    $scope.gobarging_id = false;
                }
            } else {
                $scope.fobarging_id = false;
                $scope.gobarging_id = false;
            }
        }
        console.log($scope.BunkerRateData.fo_radio);
        console.log($scope.BunkerRateData.go_radio);
    }).error(function(result) {
        logger.logError("Error Please Try Again");
    });
    
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    
    $scope.files=[];
    $scope.BunkerRateData.files=[];
    $scope.adduploadfiles=function(){
        var obj =[]

		// Ensure a file is selected before validating
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
			return;
		}

		// Client-side file format & size validation (aligned with Purchase Order)
		// allowedExtensions kept in sync with BunkerRateController.saveuploadfile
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

		obj = $filter('filter')($scope.BunkerRateData.files, {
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
							$scope.files.push($scope.excelfile);
							if ($scope.BunkerRateData.files == undefined || $scope.BunkerRateData.files == null || $scope.BunkerRateData.files == '') {
								$scope.BunkerRateData.files = [];
							}
							$scope.BunkerRateData.files.push({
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
    
    $scope.deleteuploadfiles=function(filename){
        $scope.tempfiles=[];
        $scope.tempfilename=[];
        angular.forEach($scope.files, function(row, index) {
            if(filename != row.name){
                $scope.tempfiles.push(row);
            }
            
        });
        
        angular.forEach($scope.BunkerRateData.files, function(row, index) {
            if(filename != row.filename){
                $scope.tempfilename.push(row);
            }
            
        });
        $scope.files=$scope.tempfiles;
        $scope.BunkerRateData.files=$scope.tempfilename;
        
    }
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }

    /**
     * update
     */
    
    $rootScope.edituploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    
    $scope.quotesfiles=[];
    $scope.BunkerRateData.quotesfiles=[];
    $scope.edituploadfiles=function(){
        var obj =[]
        
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.BunkerRateData.quotesfiles, {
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
							$scope.quotesfiles.push($scope.excelfile);
							if ($scope.BunkerRateData.quotesfiles == undefined || $scope.BunkerRateData.quotesfiles == null || $scope.BunkerRateData.quotesfiles == '') {
								$scope.BunkerRateData.quotesfiles = [];
							}
							$scope.BunkerRateData.quotesfiles.push({
								filename: $scope.excelfile.name,
								filepath: '', quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

    }
    
    $scope.downloadeditFile = function(id) {
        $("#tbeditExport"+id).bind('click', function() {
            //  alert('clicked');

        });
        $("#tbeditExport"+id).simulateClick('click');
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
    
    $scope.deleteuploadfilesinedit=function(filename){
        $scope.tempfiles=[];
        $scope.tempfilename=[];
        angular.forEach($scope.quotesfiles, function(row, index) {
            if(filename != row.name){
                $scope.tempfiles.push(row);
            }
            
        });
        
        angular.forEach($scope.BunkerRateData.quotesfiles, function(row, index) {
            if(filename != row.filename){
                $scope.tempfilename.push(row);
            }
            
        });
        $scope.quotesfiles=$scope.tempfiles;
        $scope.BunkerRateData.quotesfiles=$scope.tempfilename;
        
    }
    
    
    
    $scope.update = function(BunkerRateDataForm, BunkerRateData, BunkerRateDataValidateData) {
        console.log("BunkerRateDataForm");
        console.log(BunkerRateDataForm);
        $scope.BunkerRateData.quotationId = selectedBunkerQuotation;
        if (new validationService().checkFormValidity(BunkerRateDataForm)) {
            $scope.submitted == true;
            var updateData = $scope.BunkerRateData;
            console.log("updateData");
            console.log(updateData);

            $http.post('bunkerRate/update', updateData).success(function(result) {
                console.log(result);
                console.log('result');
                if (result.success == true) {
                	
                	
    				angular.forEach($scope.files, function(files, index) {
    					var frmData = new FormData();
    					frmData.append("file", files);
    					//frmData.append("bunkerReqNo", result.bunkerRate.bunkerRequestNo	);
    					frmData.append("bunkerCode", $scope.BunkerRateData.bunkerRequestNo);
    					$.ajax({
    						type: "POST",
    						url: "bunkerRate/saveuploadfile",
    						data: frmData,
    						contentType: false,
    						processData: false,
    						success: function(result) {
    							logger.logSuccess("File Uploaded Sucessfully!");
    							$location.path("/bunkerQuote/list");
    						}
    					});
    				});
    				
    				angular.forEach($scope.quotesfiles, function(quotesfiles, index) {
    					var frmData = new FormData();
    					frmData.append("file", quotesfiles);
    					//frmData.append("bunkerReqNo", result.bunkerRate.bunkerRequestNo	);
    					frmData.append("bunkerCode", $scope.BunkerRateData.quotationId);
    					$.ajax({
    						type: "POST",
    						url: "bunkerRate/saveuploadfile",
    						data: frmData,
    						contentType: false,
    						processData: false,
    						success: function(result) {
    							logger.logSuccess("File Uploaded Sucessfully!");
    							//$location.path("/bunkerQuote/list");
    						}
    					});
    				});
                	
                    logger.logSuccess("Updated Sucessfully");
                    $scope.cancelb();
                } else {
                    logger.logError("Error while updating");
                }
            }).error(function(result) {
            });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(BunkerRateDataForm.$validationSummary), 100000, 'trustedHtml');
        }
    }
    
   
 $scope.draftUpdate = function(BunkerRateDataForm, BunkerRateData, BunkerRateDataValidateData) {
        
        if (new validationService().checkFormValidity(BunkerRateDataForm)) {
            var supDate = $("#supplyDate").val();
            var supToDate = $("#supplyToDate").val();
            $scope.BunkerRateData.quotationId = selectedBunkerQuotation;
            var updateData = {
                quotationId : selectedBunkerQuotation,
                voyage :  $scope.BunkerRateData.voyage,
                supplierName : $scope.BunkerRateData.supplierName,
                bunkerRequestNo : $scope.BunkerRateData.bunkerRequestNo,
                qdate : $scope.BunkerRateData.qdate,
                fueloil : $scope.BunkerRateData.fueloil,
                gasoil : $scope.BunkerRateData.gasoil,
                lsMgo : $scope.BunkerRateData.lsMgo,
                fuelOilVls : $scope.BunkerRateData.fuelOilVls,
                fuelOilUls : $scope.BunkerRateData.fuelOilUls,
                miscellaneous : $scope.BunkerRateData.miscellaneous,
                remarks : $scope.BunkerRateData.remarks,
                bargingFee : $scope.BunkerRateData.bargingFee,
                fobarging : $scope.BunkerRateData.fobarging,
                gobarging : $scope.BunkerRateData.gobarging,
                fo_radio : $scope.BunkerRateData.fo_radio,
                go_radio : $scope.BunkerRateData.go_radio,
                vendorCode : $scope.BunkerRateData.vendorCode,
                vendorCurrCode : $scope.BunkerRateData.vendorCurrCode,
                vendorExgRate : $scope.BunkerRateData.vendorExgRate,
                attachment : $scope.BunkerRateData.attachment,
                pol : $scope.bunkerApprove.pol,
                surveyor : $scope.bunkerApprove.surveyor,
                companyLocation:$scope.bunkerApprove.companyLocation,
                // supplyDate : $scope.bunkerApprove.supplyDate,
                supplyDate : supDate,
                supplyToDate : supToDate

            }
            $http.post("bunkerRate/draftupdate", updateData).success(function(response) {
                console.log(response);
                if (response) {
                    logger.logSuccess("Updated Sucessfully");
                    $scope.cancelb();
                } else {
                    logger.logError("Error while updating");
                }
            })
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(BunkerRateDataForm.$validationSummary), 100000, 'trustedHtml');
        }
    }

    $scope.cancelb = function() {
        $state.go("app.commercial.bunkerRate.list");
    }
    
    $scope.cancelConfirm = function(){
        $state.go("app.commercial.bunkerRate.allquotes");
    }

    $scope.reset = function() {
        $http.get(url).success(function(result) {
            console.log("result");
            console.log(result);
            $scope.BunkerRateData = result;
            if ($scope.BunkerRateData.bunkerRequestNo != "") {
                if ($scope.BunkerRateData.fo_radio != "") {
                    if ($scope.BunkerRateData.fo_radio == "P") {
                        $scope.fobarging_id = true;
                        $scope.BunkerRateData.fo_radio = "PMT";
                    } else if ($scope.BunkerRateData.fo_radio == "L") {
                        $scope.fobarging_id = true;
                        $scope.BunkerRateData.fo_radio = "LUMSUM"
                    } else {
                        $scope.fobarging_id = false;
                    }
                } else {
                    $scope.fobarging_id = false;
                    $scope.gobarging_id = false;
                }
                if ($scope.BunkerRateData.go_radio != "") {
                    if ($scope.BunkerRateData.go_radio == "P") {
                        $scope.gobarging_id = true;
                        $scope.BunkerRateData.go_radio = "PMT";
                    } else if ($scope.BunkerRateData.go_radio == "L") {
                        $scope.gobarging_id = true;
                        $scope.BunkerRateData.go_radio = "LUMSUM";
                    } else {
                        $scope.gobarging_id = false;
                    }
                } else {
                    $scope.fobarging_id = false;
                    $scope.gobarging_id = false;
                }
            }
            console.log($scope.BunkerRateData.fo_radio);
            console.log($scope.BunkerRateData.go_radio);
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.draftapproveBunker = function(BunkerRateDataForm, BunkerRateData, BunkerRateDataValidateData) {
        $('#draftApproveBunk').attr('disabled', true);
        if (new validationService().checkFormValidity(BunkerRateDataForm)) {
            var supDate = $("#supplyDate").val();
            var supToDate = $("#supplyToDate").val();
            var bunkerApprove = {
                quotationId : selectedBunkerQuotation,
                supplierName : $scope.BunkerRateData.supplierName,
                bunkerRequestNo : $scope.BunkerRateData.bunkerRequestNo,
                qdate : $scope.BunkerRateData.qdate,
                fueloil : $scope.BunkerRateData.fueloil,
                gasoil : $scope.BunkerRateData.gasoil,
                miscellaneous : $scope.BunkerRateData.miscellaneous,
                remarks : $scope.BunkerRateData.remarks,
                bargingFee : $scope.BunkerRateData.bargingFee,
                fobarging : $scope.BunkerRateData.fobarging,
                gobarging : $scope.BunkerRateData.gobarging,
                fo_radio : $scope.BunkerRateData.fo_radio,
                go_radio : $scope.BunkerRateData.go_radio,
                vendorCode : $scope.BunkerRateData.vendorCode,
                vendorCurrCode : $scope.BunkerRateData.vendorCurrCode,
                vendorExgRate : $scope.BunkerRateData.vendorExgRate,
                attachment : $scope.BunkerRateData.attachment,
                pol : $scope.bunkerApprove.pol,
                surveyor : $scope.bunkerApprove.surveyor,
                companyLocation:$scope.bunkerApprove.companyLocation,
                // supplyDate : $scope.bunkerApprove.supplyDate,
                supplyDate : supDate,
                supplyToDate : supToDate,
                discount:BunkerRateData.discount,
                discountamount:BunkerRateData.discountamount,
                taxamount: BunkerRateData.taxamount,
                totalamount:BunkerRateData.totalamount,
                grandtotalamount:BunkerRateData.grandtotalamount,
                attachment1:BunkerRateData.attachment1

            }
            $http.post("bunkerRate/draftapproveBunker", bunkerApprove).success(function(response) {
                console.log(response);
                if (response) {
                    logger.logSuccess("Bunker Rate Draft Approved Successfully");
                    $scope.cancelb();
                	$('#draftApproveBunk').attr('disabled', false);
                } else {
                    logger.logError("Bunker Rate Not Draft Approved");
                	$('#draftApproveBunk').attr('disabled', false);
                }
            })
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(BunkerRateDataForm.$validationSummary), 100000, 'trustedHtml');
        }
    }
    
$scope.approveBunker = function(BunkerRateDataForm, BunkerRateData, BunkerRateDataValidateData) {
        $('#approveBunk').attr('disabled', true);
        var supDate = $("#supplyDate").val();
        var supToDate = $("#supplyToDate").val();
        var bunkerApprove = {
            quotationId : selectedBunkerQuotation,
            supplierName : $scope.BunkerRateData.supplierName,
            bunkerRequestNo : $scope.BunkerRateData.bunkerRequestNo,
            qdate : $scope.BunkerRateData.qdate,
            fueloil : $scope.BunkerRateData.fueloil,
            gasoil : $scope.BunkerRateData.gasoil,
            fuelOilHsRate : $scope.BunkerRateData.fuelOilHsRate,
            fuelOilVlsRate : $scope.BunkerRateData.fuelOilVlsRate,
            lsMgoRate : $scope.BunkerRateData.lsMgoRate,
            miscellaneous : $scope.BunkerRateData.miscellaneous,
            remarks : $scope.BunkerRateData.remarks,
            bargingFee : $scope.BunkerRateData.bargingFee,
            fobarging : $scope.BunkerRateData.fobarging,
            gobarging : $scope.BunkerRateData.gobarging,
            fo_radio : $scope.BunkerRateData.fo_radio,
            go_radio : $scope.BunkerRateData.go_radio,
            vendorCode : $scope.BunkerRateData.vendorCode,
            vendorCurrCode : $scope.BunkerRateData.vendorCurrCode,
            vendorExgRate : $scope.BunkerRateData.vendorExgRate,
            attachment : $scope.BunkerRateData.attachment,
            pol : $scope.bunkerApprove.pol,
            surveyor : $scope.bunkerApprove.surveyor,
            companyLocation:$scope.bunkerApprove.companyLocation,
            // supplyDate : $scope.bunkerApprove.supplyDate,
            supplyDate : supDate,
            supplyToDate : supToDate,
            discount:BunkerRateData.discount,
            discountamount:BunkerRateData.discountamount,
            taxamount: BunkerRateData.taxamount,
            totalamount:BunkerRateData.totalamount,
            grandtotalamount:BunkerRateData.grandtotalamount,
            attachment1:BunkerRateData.attachment1
        }
        $http.post("bunkerRate/approveBunker", bunkerApprove).success(function(response) {
            console.log(response);
            if (response.success) {
                logger.logSuccess("Bunker Rate Approved Successfully");
                $scope.cancelb();
                $('#approveBunk').attr('disabled', false);
            } else {
                logger.logError("Bunker Rate Not Approved");
                $('#approveBunk').attr('disabled', false);
            }
        })
    }
})
app.controller('BunkerRateCntrlConfirm', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties, $controller, $stateParams) {
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.rowBunkerConfirmCollection = [];
    $scope.displayedBunkerConfirmCollection = [];
    
    $scope.bunkerconfirm = {
            vesselName : '',
            portName : ''
        }
    
    $scope.getDropdownList = function() {
    $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
    })
    
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.portList = datas;
    })
 
    
    }
    $scope.getDropdownList();
    $scope.getConfirmList = function() {
        var url = 'bunkerRate/bunkerConfirmList';
        $http.get(url).success(function(data) {            
            $scope.rowBunkerConfirmCollection = $scope.rowBunkerConfirmCollection.concat(data.objBunkerRate.bunkerConfirmList);            
            sharedProperties.setObject($scope.emptyObject);
            $scope.showEmptyLabel = $scope.rowBunkerConfirmCollection.length == 0 ? true : false;            
        }).error(function(data) {

            logger.logError("Please Try Again");
        });
    }
    $scope.getConfirmList();
    
    $scope.getsearchList=function(){
        debugger;
        $http.post('bunkerRate/search',$scope.bunkerconfirm).success(function(result){
            if (result) {
                $scope.rowBunkerConfirmCollection = result.objBunkerRate.bunkerConfirmList;            
//                sharedProperties.setObject($scope.emptyObject);
//                $scope.showEmptyLabel = $scope.rowBunkerConfirmCollection.length == 0 ? true : false;            
            }
        }).error(function (result){
            logger.logError("Error Please Try Again");
        });
    }
    $scope.reset =function(){
        
  
        $scope.bunkerconfirm.vesselName= '';
        $scope.bunkerconfirm.portName= '';
        $scope.getConfirmList();
   
    }
    
    $scope.cancelConfirm = function(){
        $state.go("app.commercial.bunkerRate.list");
    }
    
    $scope.printBunkerConfirmList = function(bunkerConfirmRefNo,bunkerRequestNo,quotationId){
        var url="bunkerRate/printbunkerconfirm?bunkerRequestNo="+bunkerRequestNo+"&quotationId="+quotationId;
        //var mywindow = window.open(url, '', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        var mywindow = $window.open(url, 'Simatech', 'height=600,width=800,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        mywindow.print();
        
    }
    $scope.sendMail= function(obj){
        console.log(obj);
        if(obj.bunkerConfirmRefNo != undefined && obj.bunkerConfirmRefNo != ''){
            $http.post('bunkerRate/sendMailToBunkerSupplier?bunkerConfRefNo='+obj.bunkerConfirmRefNo).success(function(response) {
               if(response.success){
                   logger.logSuccess('Mail Sent Successfully..!');
               }else{
                   logger.logError('Unable to Send Mail...!');
               }
            });
        }else{
            logger.logError('Please select bunker Confirm No');
        }
    }
    
    
    $scope.reqSurvey = function(confirmRob) {
	$scope.confirmationRow = confirmRob;
   ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerRate/BunkerSurveyReq',
            		controller : $controller('bunkerSurveyReqDetails', {
                	$stateParams :$stateParams,
                	$scope : $scope, 
                	$rootScope :$rootScope, 
                	$http:$http, 
                	$location:$location,
                	logger:logger, 
                	utilsService:utilsService, 
                	$state:$state, 
                	$window:$window
            	}),
            	showClose : false,
            	closeByDocument : false,
            	closeByEscape : false,
            	preCloseCallback : $scope.getTranslationListUtil
        		});
                 
   } 
});


app.controller('bunkerSurveyReqDetails', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
	$scope.bunkerConfNo = $scope.confirmationRow.bunkerConfirmRefNo;
	$scope.getConfirmList = function() {
        var url = 'bunkerRate/bunkerConfirmList';
        $http.get(url).success(function(data) {            
            $scope.rowBunkerConfirmCollection = data.objBunkerRate.bunkerConfirmList;            
            sharedProperties.setObject($scope.emptyObject);
            $scope.showEmptyLabel = $scope.rowBunkerConfirmCollection.length == 0 ? true : false;            
        }).error(function(data) {

            logger.logError("Please Try Again");
        });
    }
	$scope.reqSurveyConf = function() {
		$http.post('bunkerRate/requestSurvey', $scope.confirmationRow).success(function(result) {
			if (result.success == true) {
				logger.logSuccess("Survey Requested Sucessfully");
				$scope.cancel();
    			$scope.getConfirmList();
			} else {
				logger.logError(result.message);
				$scope.cancel();
			}
		}).error(function(result) {
			logger.logError(result);
			$scope.cancel();
		});
    }
  
});

app.controller('allBunkerquotes', function($scope, $rootScope, $http, $location, logger,
	$log, ngDialog, $modal, utilsService, $window, $state, sharedProperties,
	$stateParams, validationService, toaster) {

	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;

	$scope.getConfirmList = function() {
		var url = 'bunkerRate/allbunkerQuoteList';
		$http.get(url).success(function(data) {
			$scope.rowCollection = [];
			$scope.rowCollection = $scope.rowCollection.concat(
				data.objBunkerRate.bunkerConfirmList
			);
			$scope.showEmptyLabel = ($scope.rowCollection.length === 0);
		}).error(function() {
			logger.logError("Please Try Again");
		});
	};
	$scope.getConfirmList();
	
	$scope.loadSubList = function(rowIndex) {
		$scope.rowCollection[rowIndex].isSubListStatus =
			!$scope.rowCollection[rowIndex].isSubListStatus;
	};

	$scope.view1 = function(quotationId) {
		$location.url('/bunkerRate/viewpage?quotationId=' + quotationId);
	};

	$scope.downloadFile = function(filePath, fileName, fileObj) {

		if (fileObj) {
			fileObj.downloading = true;
		}

		var contextPath = $window.location.pathname.split('/')[1];
		var url = '/' + contextPath + '/bunkerRate/downloadFile'
			+ '?filePath=' + encodeURIComponent(filePath)
			+ '&fileName=' + encodeURIComponent(fileName);
		var iframe = document.getElementById('hidden-downloader');
		if (!iframe) {
			iframe = document.createElement('iframe');
			iframe.id = 'hidden-downloader';
			iframe.style.display = 'none';
			document.body.appendChild(iframe);
		}
		iframe.src = url;

		if (fileObj) {
			setTimeout(function() {
				$scope.$apply(function() {
					fileObj.downloading = false;
				});
			}, 3000);
		}
	};

	$scope.cancelConfirm = function() {
		$state.go("app.commercial.bunkerRate.list");
	};
});

