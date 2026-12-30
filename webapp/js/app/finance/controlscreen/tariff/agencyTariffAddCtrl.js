'use strict';
app.controller('agencyTariffAddCtrl', function($scope, ngDialog, $rootScope, $http, $location,$injector,logger,$timeout, utilsService, $state, sharedProperties, $window,$filter) {
    $scope.tempData={};
    $scope.agentNameList=[];
    $scope.resetAgencyTariff= function(){
        $scope.AgencyTariffData = {
                agencyTariffId:0,
                agentId:'',
                agentCode:'',
                agentName : '',
                agentAddress:'',
                service : '',
                slot:[],
                pols:[],
                customerCodes:'',
                customer:[],
                voyage : '',
                pol : '',
                currency : '',
                transhipmentCurrency : '', // NEWLY ADDED BY SUNDAR
                companyName:'',
                companyAddress:'',
                location:'',
                principal:'',
                agreePeriod:'i',
                fromDate:'',
                toDate:'',
                effectiveDate:'',
                effectiveToDate:'',
                noticePeriod:'',
                paymentTerms:'both',
                attendanceFeesSSF:'',
                attendanceFeesNonSSF:'',
                supervisionFeesSSF: '0' , // NEWLY ADDED BY SUNDAR
                supervisionFeesNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
                gstSSF: '0' , // NEWLY ADDED BY SUNDAR
                gstNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
                dardanellesInSSF: '0' , // NEWLY ADDED BY SUNDAR
                dardanellesInNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
                dardanellesOutSSF: '0' , // NEWLY ADDED BY SUNDAR
                dardanellesOutNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
                communicationsDardanellesInSSF: '0' , // NEWLY ADDED BY SUNDAR
                communicationsDardanellesInNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
                communicationsDardanellesOutSSF: '0' , // NEWLY ADDED BY SUNDAR
                communicationsDardanellesOutNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
                informationServiceFeesSSF: '0' , // NEWLY ADDED BY SUNDAR
                informationServiceFeesNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
                berthingFacilitateFeesSSF: '0' , // NEWLY ADDED BY SUNDAR
                berthingFacilitateFeesNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
                administrativeFeeSSF: '0' , // NEWLY ADDED BY JAWAHIR
                administrativeFeeNonSSF: '0' ,  // NEWLY ADDED BY JAWAHIR
                agencyFeePaymentBasis:'call',
                agencyFeesSSF:'',
                agencyFeesNonSSF:'',
                commissionPaymentBasis:'Term',
                expLadenPaymentBasics:'Term',
                tbexpLadenPaymentBasics:'Term',
                expEmtyPaymentBasics:'Term',
                impLadenPaymentBasics:'Term',
                impEmptyPaymentBasics:'Term',
                spclcustomerCodes:'',
                spclcustomer:[],
                spclexpLadenPaymentBasics:'Term',
                spclexpEmtyPaymentBasics:'Term',
                spclimpLadenPaymentBasics:'Term',
                spclimpEmptyPaymentBasics:'Term',
                spclexportLadenSSF:'',
               spclexportLadenNonSSF:'',
                spclexportEmptySSF:'',
                spclexportEmptyNonSSF:'',
                spclimportLandanSSF:'',
                spclimportLandanNonSSF:'',
                spclimportEmptySSF:'',
                spclimportEmptyNonSSF:'',
                exportLadenSSF:'',
                exportLadenNonSSF:'',
                exportEmptySSF:'',
                exportEmptyNonSSF:'',
                importLandanSSF:'',
                importLandanNonSSF:'',
                importEmptySSF:'',
                importEmptyNonSSF:'',
                exportLadenTwenty:'', // NEWLY ADDED BY SUNDAR
                exportLadenFourty:'', // NEWLY ADDED BY SUNDAR
                exportEmptyTwenty:'', // NEWLY ADDED BY SUNDAR
                exportEmptyFourty:'', // NEWLY ADDED BY SUNDAR
                importLadenTwenty:'', // NEWLY ADDED BY SUNDAR
                importLadenFourty:'', // NEWLY ADDED BY SUNDAR
                importEmptyTwenty:'', // NEWLY ADDED BY SUNDAR
                importEmptyFourty:'', // NEWLY ADDED BY SUNDAR
                transExportLadenTwenty:'', // NEWLY ADDED BY SUNDAR
                transExportLadenFourty:'', // NEWLY ADDED BY SUNDAR
                transExportEmptyTwenty:'', // NEWLY ADDED BY SUNDAR
                transExportEmptyFourty:'', // NEWLY ADDED BY SUNDAR
                transImportLadenTwenty:'', // NEWLY ADDED BY SUNDAR
                transImportLadenFourty:'', // NEWLY ADDED BY SUNDAR
                transImportEmptyTwenty:'', // NEWLY ADDED BY SUNDAR
                transImportEmptyFourty:'', // NEWLY ADDED BY SUNDAR
                tbImportEmptyNonSSF:'',
                agencyConveyanceSSF:'',
                agencyConveyanceNonSSF:'',
                agencyConveyancePaymentBasis:'call',
                agencyCommunicationSSF:'',
                agencyCommunicationNonSSF:'',
                transportationSundriesSSF: '0' , // NEWLY ADDED BY SUNDAR
                transportationSundriesNonSSF: '0' , // NEWLY ADDED BY SUNDAR
                stampDutyPostStampsSSF: '0' , // NEWLY ADDED BY JAWAHIR
                stampDutyPostStampsNonSSF: '0' , // NEWLY ADDED BY JAWAHIR
				correspondenceSSF: '0' , // NEWLY ADDED BY JAWAHIR
				correspondenceNonSSF: '0' , // NEWLY ADDED BY JAWAHIR
				correspondenceBasis:'call', // NEWLY ADDED BY JAWAHIR
				customsClearanceSSF: '0' , // NEWLY ADDED BY JAWAHIR
				customsClearanceNonSSF: '0' , // NEWLY ADDED BY JAWAHIR
				customsClearanceBasis:'call', // NEWLY ADDED BY JAWAHIR
				carHireSSF: '0' , // NEWLY ADDED BY JAWAHIR
				carHireNonSSF: '0' , // NEWLY ADDED BY JAWAHIR
				carHireBasis:'call', // NEWLY ADDED BY JAWAHIR
                agencyCommunicationBasis:'call',
                transportationSundriesBasis:'call',
				stampDutyPostStampsBasis:'call',
                othersSSF:'',
                othersNonSSF:'',
                othersPaymentBasis:'call',
                serviceName:'',
                noticePeriodType:'',
                extraCharges:[],
                editFix: true,
                files : [],
       		    addblock : false,
       		    slotKillImpPaymentBasics : 'Term', // NEWLY ADDED BY SUNDAR
       		    slotKillExpPaymentBasics : 'Term', // NEWLY ADDED BY SUNDAR
       		    slotKillImportSSF : '', // NEWLY ADDED BY SUNDAR
       		    slotKillImportNonSSF : '', // NEWLY ADDED BY SUNDAR
                slotKillExportSSF : '', // NEWLY ADDED BY SUNDAR
                slotKillExportNonSSF : '' // NEWLY ADDED BY SUNDAR
            };
     };
	 
	 $scope.isEffectiveDateChanged = false;
	 
	 $scope.effectiveDateChanged = function() {
		$scope.isEffectiveDateChanged = true;
	 }
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
     
     
 /*     $rootScope.uploadFile = function(element) {
            $timeout(function() {
            $scope.AgencyTariffData.addblock=false;
            }, 100);
            $scope.excelfile = element.files[0];
            //special character with file name changes //
           
            var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
            $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
        }
        $scope.files=[];
    
    $scope.adduploadfiles = function() {
        $scope.AgencyTariffData.addblock=true;
        var obj = []
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
	 if($scope.AgencyTariffData.fileList==null){
                    $scope.AgencyTariffData.fileList = [];
                }
            obj = $filter('filter')($scope.AgencyTariffData.files, {
                filename : $scope.excelfile.name
            }, true);
        }

       var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.AgencyTariffData.files = [];
			$scope.excelfile.name = '';
			$scope.excelfile = '';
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
							$scope.AgencyTariffData.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								invoiceno: ''
							});
						}, 1000);
					}
				}
			});

		}

	}
	
	     $scope.deleteuploadfiles = function(filelist,filename,index) {
            $scope.tempfiles = [];
            $scope.tempfilename = [];
            $scope.AgencyTariffData.filename = filename;
            console.log($scope.AgencyTariffData);
            angular.forEach($scope.files, function(row, index) {
                if (filename != row.name) {
                    $scope.tempfiles.push(row);
                }

            });
            
             var myURL = 'app/agencyTariff/deleteFile';
        $http({
            method : 'post',
            url : myURL,
            data : $scope.AgencyTariffData,
        }).success(function(data) {
            if (data == true) {
                angular.forEach(filelist, function(row, index) {
               if (filename != row.filename) {
                    $scope.tempfilename.push(row);
                }

            });
            }
        })
        $timeout(function() {
            $scope.AgencyTariffData.addblock=false;
            }, 100);
            $scope.files = $scope.tempfiles;
            $scope.AgencyTariffData.fileList = $scope.tempfilename;

        } */
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.Temp={};
    $scope.objPrincipal={};
    $scope.resetAgencyTariffEdit=function(){
        angular.copy($scope.tempData, $scope.AgencyTariffData);
    };
    $scope.emptyobject = {};
    // Injector
    var $validationProvider = $injector.get('$validation');
    // Callback method
    $scope.success = function(message) {
       $scope.saveAgencyTariff();
    };

    $scope.error = function(message) {
        //logger.logErrorHtml(sharedProperties.getErrorObject());
        logger.logError('Please correct the errors'+ logger.getErrorHtml(sharedProperties.getErrorObject()));
    };
    
    
    $scope.submit = function() {
        $scope.saveAgencyTariff();
     //   $validationProvider.validate(agencyTariffAddForm).success($scope.success).error($scope.error);

    };
    $scope.onChangeDecimal =function(model,num){
        var floatnum=parseFloat(Math.round(num * 100) / 100).toFixed(2);
        $('#'+model).val(floatnum);
        return floatnum;
    }
    
 
    $scope.agencyGenerateTariff={
            principleName:'',
            managingOffice:'',
            agentName:'',
            agentaddress:'',
            portAddress:'',
            agreementDate:'',
            location:'',
            currency:'',
            transhipmentCurrency : '', // NEWLY ADDED BY SUNDAR
            importLadenSSF:'',
            basicPayOfCommission:'',
            importEmptySSF:'',
            exportLadenSSF:'',
            exportEmptySSF:'',
            exportLadenNonSSF:'',
            exportEmptyNonSSF:'',
            importLadenNonSSF:'',
            spclexportLadenSSF:'',
            spclexportLadenNonSSF:'',
             spclexportEmptySSF:'',
             spclexportEmptyNonSSF:'',
             spclimportLandanSSF:'',
             spclimportLandanNonSSF:'',
             spclimportEmptySSF:'',
             spclimportEmptyNonSSF:'',
            mlo:'',
             slotKillImportSSF : '', // NEWLY ADDED BY SUNDAR
             slotKillImportNonSSF : '', // NEWLY ADDED BY SUNDAR
             slotKillExportSSF : '', // NEWLY ADDED BY SUNDAR
             slotKillExportNonSSF : '' // NEWLY ADDED BY SUNDAR
             
    }
    $scope.generateDatas = function(){  
        var genValue={};
        $scope.agencyGenerateTariff= angular.copy($scope.AgencyTariffData);     
        genValue["agency"]= $scope.agencyGenerateTariff;
        $state.go('app.finance.controlscreen.tariff.agencytariff.generate',({'agencyView':angular.toJson(genValue)}));
    };
    
   

    $scope.saveAgencyTariff = function() {
        $scope.AgencyTariffData.effectiveDate=$('#effectiveDate').val();
        $scope.AgencyTariffData.effectiveToDate=$('#effectiveToDate').val();
        $scope.AgencyTariffData.fromDate=$('#fromDate').val();
        $scope.AgencyTariffData.toDate=$('#toDate').val();
        
        $scope.AgencyTariffData.exportLadenSSF=$('#exportLadenSSFTxt').val();
        $scope.AgencyTariffData.tbExportLadenSSF=$('#tbExportLadenSSFTxt').val();
        
        $scope.AgencyTariffData.exportLadenNonSSF=$('#exportLadenNonSSFTxt').val();
        $scope.AgencyTariffData.tbExportLadenNonSSF=$('#tbExportLadenNonSSFTxt').val();
        
        $scope.AgencyTariffData.exportEmptySSF=$('#exportEmptySSFTxt').val();
        $scope.AgencyTariffData.tbExportEmptySSF=$('#tbExportEmptySSFTxt').val();
        
        $scope.AgencyTariffData.exportEmptyNonSSF=$('#exportEmptyNonSSFTxt').val();
        $scope.AgencyTariffData.tbExportEmptyNonSSF=$('#tbExportEmptyNonSSFTxt').val();
        
        $scope.AgencyTariffData.importLandanSSF=$('#importLandanSSFTxt').val();
        $scope.AgencyTariffData.tbImportLandanSSF=$('#tbImportLandanSSFTxt').val();
        
        $scope.AgencyTariffData.importLandanNonSSF=$('#importLandanNonSSFTxt').val();
        $scope.AgencyTariffData.tbImportLandanNonSSF=$('#tbImportLandanNonSSFTxt').val();
        
        $scope.AgencyTariffData.importEmptySSF=$('#importEmptySSFTxt').val();
        $scope.AgencyTariffData.tbImportEmptySSF=$('#tbImportEmptySSFTxt').val();
        
        $scope.AgencyTariffData.importEmptyNonSSF=$('#importEmptyNonSSFTxt').val();
        $scope.AgencyTariffData.tbImportEmptyNonSSF=$('#tbImportEmptyNonSSFTxt').val();
        
        // NEWLY ADDED BY SUNDAR
        
        $scope.AgencyTariffData.exportLadenTwenty = $('#exportLadenTwentyTxt').val();
        $scope.AgencyTariffData.exportLadenFourty = $('#exportLadenFourtyTxt').val();
        $scope.AgencyTariffData.exportEmptyTwenty = $('#exportEmptyTwentyTxt').val();
        $scope.AgencyTariffData.exportEmptyFourty = $('#exportEmptyFourtyTxt').val();
        $scope.AgencyTariffData.importLadenTwenty = $('#importLadenTwentyTxt').val();
        $scope.AgencyTariffData.importLadenFourty = $('#importLadenFourtyTxt').val();
        $scope.AgencyTariffData.importEmptyTwenty = $('#importEmptyTwentyTxt').val();
        $scope.AgencyTariffData.importEmptyFourty = $('#importEmptyFourtyTxt').val();
        
        $scope.AgencyTariffData.transExportLadenTwenty = $('#transExportLadenTwentyTxt').val();
        $scope.AgencyTariffData.transExportLadenFourty = $('#transExportLadenFourtyTxt').val();
        $scope.AgencyTariffData.transExportEmptyTwenty = $('#transExportEmptyTwentyTxt').val();
        $scope.AgencyTariffData.transExportEmptyFourty = $('#transExportEmptyFourtyTxt').val();
        $scope.AgencyTariffData.transImportLadenTwenty = $('#transImportLadenTwentyTxt').val();
        $scope.AgencyTariffData.transImportLadenFourty = $('#transImportLadenFourtyTxt').val();
        $scope.AgencyTariffData.transImportEmptyTwenty = $('#transImportEmptyTwentyTxt').val();
        $scope.AgencyTariffData.transImportEmptyFourty = $('#transImportEmptyFourtyTxt').val();
        
        // END
        
        // NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION START
        
        $scope.AgencyTariffData.slotKillImportSSF = $('#slotKillImportSSFTxt').val();
        $scope.AgencyTariffData.slotKillImportNonSSF = $('#slotKillImportNonSSFTxt').val();
        $scope.AgencyTariffData.slotKillExportSSF = $('#slotKillExportSSFTxt').val();
        $scope.AgencyTariffData.slotKillExportNonSSF = $('#slotKillExportNonSSFTxt').val();
        
        // NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION END
        
        //Special
        $scope.AgencyTariffData.spclexportLadenSSF=$('#spclexportLadenSSFTxt').val();
        $scope.AgencyTariffData.spclexportLadenNonSSF=$('#spclexportLadenNonSSFTxt').val();
        $scope.AgencyTariffData.spclexportEmptySSF=$('#spclexportEmptySSFTxt').val();
        $scope.AgencyTariffData.spclexportEmptyNonSSF=$('#spclexportEmptyNonSSFTxt').val();
        $scope.AgencyTariffData.spclimportLandanSSF=$('#spclimportLandanSSFTxt').val();
        $scope.AgencyTariffData.spclimportLandanNonSSF=$('#spclimportLandanNonSSFTxt').val();
        $scope.AgencyTariffData.spclimportEmptySSF=$('#spclimportEmptySSFTxt').val();
        $scope.AgencyTariffData.spclimportEmptyNonSSF=$('#spclimportEmptyNonSSFTxt').val();
        //
        $scope.AgencyTariffData.agencyConveyanceSSF=$('#agencyConveyanceSSFTxt').val();
        $scope.AgencyTariffData.agencyConveyanceNonSSF=$('#agencyConveyanceNonSSFTxt').val();
        $scope.AgencyTariffData.agencyCommunicationSSF=$('#agencyCommunicationSSFTxt').val();
        $scope.AgencyTariffData.agencyCommunicationNonSSF=$('#agencyCommunicationNonSSFTxt').val();
        $scope.AgencyTariffData.transportationSundriesSSF=$('#transportationSundriesSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.transportationSundriesNonSSF=$('#transportationSundriesNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.stampDutyPostStampsSSF=$('#stampDutyPostStampsSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.stampDutyPostStampsNonSSF=$('#stampDutyPostStampsNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.correspondenceSSF=$('#correspondenceSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.correspondenceNonSSF=$('#correspondenceNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.customsClearanceSSF=$('#customsClearanceSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.customsClearanceNonSSF=$('#customsClearanceNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.carHireSSF=$('#carHireSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.carHireNonSSF=$('#carHireNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.othersSSF=$('#othersSSFTxt').val();
        $scope.AgencyTariffData.othersNonSSF=$('#othersNonSSFTxt').val();
        $scope.AgencyTariffData.attendanceFeesSSF=$('#attendanceFeesSSFTxt').val();
        $scope.AgencyTariffData.attendanceFeesNonSSF=$('#attendanceFeesNonSSFTxt').val();
        $scope.AgencyTariffData.supervisionFeesSSF=$('#supervisionFeesSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.supervisionFeesNonSSF=$('#supervisionFeesNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.gstSSF=$('#gstSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.gstNonSSF=$('#gstNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.dardanellesInSSF=$('#dardanellesInSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.dardanellesInNonSSF=$('#dardanellesInNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.dardanellesOutSSF=$('#dardanellesOutSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.dardanellesOutNonSSF=$('#dardanellesOutNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.communicationsDardanellesInSSF=$('#communicationsDardanellesInSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.communicationsDardanellesInNonSSF=$('#communicationsDardanellesInNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.communicationsDardanellesOutSSF=$('#communicationsDardanellesOutSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.communicationsDardanellesOutNonSSF=$('#communicationsDardanellesOutNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.informationServiceFeesSSF=$('#informationServiceFeesSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.informationServiceFeesNonSSF=$('#informationServiceFeesNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.berthingFacilitateFeesSSF=$('#berthingFacilitateFeesSSFTxt').val(); // NEWLY ADDED BY SUNDAR
        $scope.AgencyTariffData.berthingFacilitateFeesNonSSF=$('#berthingFacilitateFeesNonSSFTxt').val(); // NEWLY ADDED BY SUNDAR
		$scope.AgencyTariffData.administrativeFeeSSF=$('#administrativeFeeSSFTxt').val(); // NEWLY ADDED BY JAWAHIR
		$scope.AgencyTariffData.administrativeFeeNonSSF=$('#administrativeFeeNonSSFTxt').val(); // NEWLY ADDED BY JAWAHIR
        $scope.AgencyTariffData.lumpSumAmt=$('#lumpSumAmtTxt').val();
        var AgencyTariffData = $scope.AgencyTariffData;     
        var agentTariffId=AgencyTariffData.agentId;  
        if(AgencyTariffData.editFix==true){
            angular.forEach($scope.principalList, function(row, index) {
                if($scope.AgencyTariffData.principal ==row.id){
                    AgencyTariffData.companyName=row.companyName;
                    AgencyTariffData.companyAddress=row.companyAddress;
                    AgencyTariffData.location=row.text;
                }
            });
            var polcode="";
         
            var agentCodes="";
            if($scope.AgencyTariffData.customer.length>0){   
                angular.forEach($scope.AgencyTariffData.customer, function (item, key) {
                    if(agentCodes==""){
                        agentCodes = item;
                    }else{
                        agentCodes +=","+ item;
                    }       
                    AgencyTariffData.customerCodes = agentCodes;
                });                                  
            }else{                              
                AgencyTariffData.customerCodes = '';
            }
            
            var spclagentCodes="";
            if($scope.AgencyTariffData.spclcustomer.length>0){   
                angular.forEach($scope.AgencyTariffData.spclcustomer, function (item, key) {
                    if(spclagentCodes==""){
                        spclagentCodes = item;
                    }else{
                        spclagentCodes +=","+ item;
                    }       
                    AgencyTariffData.spclcustomerCodes = spclagentCodes;
                });                                  
            }else{                              
                AgencyTariffData.spclcustomerCodes = '';
            }
            
            var slotAgentCodes="";
            if($scope.AgencyTariffData.slot.length>0){   
                angular.forEach($scope.AgencyTariffData.slot, function (item, key) {
                    if(slotAgentCodes==""){
                        slotAgentCodes = item;
                    }else{
                        slotAgentCodes +=","+ item;
                    }       
                    AgencyTariffData.slotCodes = slotAgentCodes;
                });                                  
            }else{                              
                AgencyTariffData.slotCodes = '';
            }
            debugger;
            if(  $scope.AgencyTariffData.effectiveDate=="" && $scope.AgencyTariffData.effectiveDate==""){
                logger.logError("Enter Effective from & to dates");
            }else{
            $http.post('app/agencyTariff/CheckAgfDateRange', AgencyTariffData).success(function(result) {
                debugger;
                if (!$scope.isEffectiveDateChanged || result==true) {
                    $scope.update();
                } else {
                    logger.logError("Already Tariff exists with Eneterd Effective From & Effective To dates !");
                }
            }).error(function(result) {
            });
            }
        }else {
                AgencyTariffData.agentName=$scope.Temp.text;
                AgencyTariffData.companyName=$scope.objPrincipal.companyName;
                AgencyTariffData.companyAddress=$scope.objPrincipal.companyAddress;
                AgencyTariffData.location=$scope.objPrincipal.text;
                if(  $scope.AgencyTariffData.effectiveDate=="" && $scope.AgencyTariffData.effectiveDate==""){
                    logger.logError("Enter Effective from & to dates");
                }else{
                $http.post('app/agencyTariff/CheckAgfDateRange', AgencyTariffData).success(function(result) {
                    debugger;
                    if (result==true) {
                        $scope.add();
               } else {
               logger.logError("Already Tariff exists with Eneterd Effective From & Effective To dates !");
           }
       }).error(function(result) {
       });
        }
        }
    };
    
    $scope.add= function(){
    $http.post('app/agencyTariff/add', $scope.AgencyTariffData).success(function(result) {
        if (result.success) {
            $scope.generateDatas();
            var pcnNO = result.agencyTariffId;
           /* if ($scope.files.length > 0) {
                              
                              angular.forEach($scope.files, function(files, index) {
                                  var frmData = new FormData();
                                  frmData.append("file", files);
                                  frmData.append("agencyTariffId", pcnNO);
                                  $.ajax({
                                      type : "POST",
                                      url : "app/agencyTariff/saveuploadfile",
                                      data : frmData,
                                      contentType : false,
                                      processData : false,
                                      success : function(result) {
                                          logger.logSuccess("Created successfully!");
                                           $state.go('app.finance.controlscreen.tariff.agencytariff');
                                      }
                                  });
                              });

                          } */
        } else {
            logger.logError("Not Saved!");
        }
    }).error(function(result) {
    });
    };
    
    $scope.update= function(){
        $http.post('app/agencyTariff/update', $scope.AgencyTariffData).success(function(result) {
            if (result.success) {
	              var pcnNO = result.agencyTariffId;
				 /*if ($scope.files.length > 0) {
                              
                              angular.forEach($scope.files, function(files, index) {
                                  var frmData = new FormData();
                                  frmData.append("file", files);
                                  frmData.append("agencyTariffId", pcnNO);
                                  $.ajax({
                                      type : "POST",
                                      url : "app/agencyTariff/saveuploadfile",
                                      data : frmData,
                                      contentType : false,
                                      processData : false,
                                      success : function(result) {
                                          logger.logSuccess("Created successfully!");
                                          $state.go('app.finance.controlscreen.tariff.agencytariff');
                                      }
                                  });
                              });

                          }*/
                logger.logSuccess("Updated successfully!");
                $state.go('app.finance.controlscreen.tariff.agencytariff');
            } else {
                logger.logError("Not update!");
            }
        }).error(function(result) {
        });
        };
            
    $scope.AgencyTariffData = {
            agencyTariffId:0,
            agentId:'',
            agentCode:'',
            agentName : '',
            agentAddress:'',
            service : '',
            voyage : '',
            slot:[],
            pols:[],
            customerCodes:'',
            customer:[],
            spclcustomerCodes:'',
            spclcustomer:[],
            pol : '',
            currency : '',
            transhipmentCurrency : '', // NEWLY ADDED BY SUNDAR
            companyName:'',
            companyAddress:'',
            location:'',
            principal:'',
            agreePeriod:'i',
            fromDate:'',
            toDate:'',
            effectiveDate:'',
            noticePeriod:'',
            paymentTerms:'both',
            attendanceFeesSSF:'',
            attendanceFeesNonSSF:'',
            supervisionFeesSSF: '0', // NEWLY ADDED BY SUNDAR
            supervisionFeesNonSSF: '0', // NEWLY ADDED BY SUNDAR
            gstSSF: '0' , // NEWLY ADDED BY SUNDAR
            gstNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
            dardanellesInSSF: '0' , // NEWLY ADDED BY SUNDAR
            dardanellesInNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
            dardanellesOutSSF: '0' , // NEWLY ADDED BY SUNDAR
            dardanellesOutNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
            communicationsDardanellesInSSF: '0' , // NEWLY ADDED BY SUNDAR
            communicationsDardanellesInNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
            communicationsDardanellesOutSSF: '0' , // NEWLY ADDED BY SUNDAR
            communicationsDardanellesOutNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
            informationServiceFeesSSF: '0' , // NEWLY ADDED BY SUNDAR
            informationServiceFeesNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
            berthingFacilitateFeesSSF: '0' , // NEWLY ADDED BY SUNDAR
            berthingFacilitateFeesNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
			administrativeFeeSSF: '0' , // NEWLY ADDED BY SUNDAR
			administrativeFeeNonSSF: '0' ,  // NEWLY ADDED BY SUNDAR
            agencyFeePaymentBasis:'call',
            agencyFeesSSF:'',
            agencyFeesNonSSF:'',
            commissionPaymentBasis:'Term',
            expLadenPaymentBasics:'Term',
            tbExpLadenPaymentBasics:'Term',
            expEmtyPaymentBasics:'Term',
            tbExpEmtyPaymentBasics:'Term',
            impLadenPaymentBasics:'Term',
            tbImpLadenPaymentBasics:'Term',
            impEmptyPaymentBasics:'Term',
            tbImpEmptyPaymentBasics:'Term',
            spclexpLadenPaymentBasics:'Term',
            spclexpEmtyPaymentBasics:'Term',
            spclimpLadenPaymentBasics:'Term',
            spclimpEmptyPaymentBasics:'Term',
            spclexportLadenSSF:'',
            spclexportLadenNonSSF:'',
             spclexportEmptySSF:'',
             spclexportEmptyNonSSF:'',
             spclimportLandanSSF:'',
             spclimportLandanNonSSF:'',
             spclimportEmptySSF:'',
             spclimportEmptyNonSSF:'',
            exportLadenTwenty:'', // NEWLY ADDED BY SUNDAR
            exportLadenFourty:'', // NEWLY ADDED BY SUNDAR
            exportEmptyTwenty:'', // NEWLY ADDED BY SUNDAR
            exportEmptyFourty:'', // NEWLY ADDED BY SUNDAR
            importLadenTwenty:'', // NEWLY ADDED BY SUNDAR
            importLadenFourty:'', // NEWLY ADDED BY SUNDAR
            importEmptyTwenty:'', // NEWLY ADDED BY SUNDAR
            importEmptyFourty:'', // NEWLY ADDED BY SUNDAR
            transExportLadenTwenty:'', // NEWLY ADDED BY SUNDAR
            transExportLadenFourty:'', // NEWLY ADDED BY SUNDAR
            transExportEmptyTwenty:'', // NEWLY ADDED BY SUNDAR
            transExportEmptyFourty:'', // NEWLY ADDED BY SUNDAR
            transImportLadenTwenty:'', // NEWLY ADDED BY SUNDAR
            transImportLadenFourty:'', // NEWLY ADDED BY SUNDAR
            transImportEmptyTwenty:'', // NEWLY ADDED BY SUNDAR
            transImportEmptyFourty:'', // NEWLY ADDED BY SUNDAR
            exportLadenSSF:'',
            tbExportLadenSSF:'',
            exportLadenNonSSF:'',
            tbExportLadenNonSSF:'',
            exportEmptySSF:'',
            tbExportEmptySSF:'',
            exportEmptyNonSSF:'',
            tbExportEmptyNonSSF:'',
            importLandanSSF:'',
            tbImportLandanSSF:'',
            importLandanNonSSF:'',
            tbImportLandanNonSSF:'',
            importEmptySSF:'',
            tbImportEmptySSF:'',
            importEmptyNonSSF:'',
            agencyConveyanceSSF:'',
            agencyConveyanceNonSSF:'',
            agencyConveyancePaymentBasis:'call',
            agencyCommunicationSSF:'',
            agencyCommunicationNonSSF:'',
            transportationSundriesSSF: '0' , // NEWLY ADDED BY SUNDAR
            transportationSundriesNonSSF: '0' , // NEWLY ADDED BY SUNDAR
			stampDutyPostStampsSSF: '0' , // NEWLY ADDED BY JAWAHIR
			stampDutyPostStampsNonSSF: '0' , // NEWLY ADDED BY JAWAHIR
			correspondenceSSF: '0' , // NEWLY ADDED BY JAWAHIR
			correspondenceNonSSF: '0' , // NEWLY ADDED BY JAWAHIR
			correspondenceBasis:'call', // NEWLY ADDED BY JAWAHIR
			customsClearanceSSF: '0' , // NEWLY ADDED BY JAWAHIR
			customsClearanceNonSSF: '0' , // NEWLY ADDED BY JAWAHIR
			customsClearanceBasis:'call', // NEWLY ADDED BY JAWAHIR
			carHireSSF: '0' , // NEWLY ADDED BY JAWAHIR
			carHireNonSSF: '0' , // NEWLY ADDED BY JAWAHIR
			carHireBasis:'call', // NEWLY ADDED BY JAWAHIR
            agencyCommunicationBasis:'call',
            transportationSundriesBasis:'call',
			stampDutyPostStampsBasis:'call',
            othersSSF:'',
            othersNonSSF:'',
            othersPaymentBasis:'call',
            serviceName:'',
            noticePeriodType:'',
            lumpSumAmt:'',
            agencyLumpSum:'call',
            extraCharges:[],
            editFix:false,
            tempPolList:[],
            tempMloList:[],
            tempSlotList:[],
            files : [],
       		addblock : false,
            slotKillImpPaymentBasics : 'Term', // NEWLY ADDED BY SUNDAR
            slotKillExpPaymentBasics : 'Term', // NEWLY ADDED BY SUNDAR
            slotKillImportSSF : '', // NEWLY ADDED BY SUNDAR
            slotKillImportNonSSF : '', // NEWLY ADDED BY SUNDAR
            slotKillExportSSF : '', // NEWLY ADDED BY SUNDAR
            slotKillExportNonSSF : '' // NEWLY ADDED BY SUNDAR
        };
    
    $scope.loadOtherFeeTable = function() {
        var extraCharge={};
        extraCharge = {
                extraChargeName :'',
                extraAmount :''
        };
        $scope.AgencyTariffData.extraCharges.push(extraCharge);
    }
    $scope.loadOtherFeeTable();
    $scope.addOtherFeesRow = function(tables){
        var length=tables.length;
        var table = {
                extraChargeName :'',
                extraAmount :''
        };
        table.slNo = length+1;
        tables.push(table);
    };
    
    $scope.removeOtherFeesRow= function(table){
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
            }
        });
        $scope.AgencyTariffData.extraCharges = $scope.tablerow;
    }
    $scope.dateFromFunction= function(selectedDate){
        var sFromDate =selectedDate;
        if (sFromDate != '' && sFromDate != null){
            $scope.AgencyTariffData.fromDate = $filter('date')(sFromDate, 'dd-MM-yyyy');
        }
    };
    
    $scope.dateToFunction= function(selectedDate){
        var sToDate =selectedDate;
        if (sToDate != '' && sToDate != null){
            $scope.AgencyTariffData.toDate = $filter('date')(sToDate, 'dd-MM-yyyy');
        }
    };
    $scope.dateFunction= function(selectedDate){
    var sEffectiveDate=selectedDate;
    if (sEffectiveDate != '' && sEffectiveDate != null){
        $scope.AgencyTariffData.effectiveDate = $filter('date')(sEffectiveDate, 'dd-MM-yyyy');
    }
  };
    
    /*$scope.submit = function(agencyTariffAddForm) {
        $validationProvider.validate(agencyTariffAddForm).success($scope.success).error($scope.error);
    };
  */
    $scope.viewAgreementType=function()
    {
        if ($scope.AgencyTariffData.agreePeriod == 'd') {
            document.getElementById('fromdate').style.display = 'block';
            document.getElementById('todate').style.display = 'block';
            document.getElementById('effectivedate').style.display = 'none';
        }
        else { 
            document.getElementById('effectivedate').style.display = 'block';
            document.getElementById('fromdate').style.display = 'none';
            document.getElementById('todate').style.display = 'none';
            }          
    };
    
    $scope.viewAgreementType();

    $scope.$on('$viewContentLoaded', function(){
        //Here your view content is fully loaded !!
      });
    $scope.getPrincipal = function(){
        $http.get('app/agencyTariff/principal').success(function(datas){
         $scope.principalList=datas.principalList;   
        }).error(function(data){
    
        });
    };
    $scope.getMlo = function(){
        $http.get('app/agencyTariff/getmlo').success(function(datas){
         $scope.mloList=datas.mloList;   
         $timeout(function() { // You might need this timeout to be sure its run after DOM render.   
             $("#txtMloAgent").multiselect('destroy');
             $("#txtMloAgent").multiselect({
                 maxHeight: 200,
                 includeSelectAllOption: true,
                 selectAllText: 'Select All',
                 enableFiltering: true,
                 enableCaseInsensitiveFiltering: true,
                 filterPlaceholder: 'Search',
                 onChange: function(element, checked) {
                     var agentCodes="";
                    if($scope.AgencyTariffData.customer.length>0){   
                        angular.forEach($scope.AgencyTariffData.customer, function (item, key) {
                            if(agentCodes==""){
                                agentCodes = item;
                            }else{
                                agentCodes +=","+ item;
                            }       
                            $scope.AgencyTariffData.customerCodes = agentCodes;
                        });                                  
                    }else{                              
                        $scope.AgencyTariffData.customerCodes = '';
                    }
                 }
             });
             $("#txtMloAgent").parent().find('.btn-group').addClass('p-l-15');
         }, 2, false);     
         
         //special customer 
         $timeout(function() { // You might need this timeout to be sure its run after DOM render.   
             $("#txtMloAgent1").multiselect('destroy');
             $("#txtMloAgent1").multiselect({
                 maxHeight: 200,
                 includeSelectAllOption: true,
                 selectAllText: 'Select All',
                 enableFiltering: true,
                 enableCaseInsensitiveFiltering: true,
                 filterPlaceholder: 'Search',
                 onChange: function(element, checked) {
                     var agentCode="";
                    if($scope.AgencyTariffData.spclcustomer.length>0){   
                        angular.forEach($scope.AgencyTariffData.spclcustomer, function (item, key) {
                            if(agentCode==""){
                                agentCode = item;
                            }else{
                                agentCode +=","+ item;
                            }       
                            $scope.AgencyTariffData.spclcustomerCodes = agentCode;
                        });                                  
                    }else{                              
                        $scope.AgencyTariffData.spclcustomerCodes = '';
                    }
                 }
             });
             $("#txtMloAgent1").parent().find('.btn-group').addClass('p-l-15');
         }, 2, false);     
         
        }).error(function(data){
    
        });
    };
    $scope.getMlo();
    
    $scope.getTariffAgentName = function() {
        $http.get('app/agencyTariff/agentName').success(function(datas) {  
          $scope.agentNameList = datas.agentNameList;
          console.log("list")
          console.log($scope.agentNameList)
        }).error(function(data) {
        });
    }; 
   // $scope.getTariffAgentName();
    $scope.getSlot = function(){
        $http.get('app/agencyTariff/getslot').success(function(datas){
         $scope.slotList=datas.slotList;  
         
         $timeout(function() { // You might need this timeout to be sure its run after DOM render.                
             $("#txtSlotAgent").multiselect({
                 maxHeight: 200,
                 includeSelectAllOption: true,
                 selectAllText: 'Select All',
                 enableFiltering: true,
                 enableCaseInsensitiveFiltering: true,
                 filterPlaceholder: 'Search',
                 onChange: function(element, checked) {
                     var agentCodes="";
                    if($scope.AgencyTariffData.slot.length>0){   
                        angular.forEach($scope.AgencyTariffData.slot, function (item, key) {
                            if(agentCodes==""){
                                agentCodes = item;
                            }else{
                                agentCodes +=","+ item;
                            }       
                            $scope.AgencyTariffData.slotCodes = agentCodes;
                        });                                  
                    }else{                              
                        $scope.AgencyTariffData.slotCodes = '';
                    }
                 }
             });
             $("#txtSlotAgent").parent().find('.btn-group').addClass('p-l-15');
         }, 2, false);     
        }).error(function(data){
    
        });
    };
    $scope.getSlot();
    
    $scope.onRadioChange= function(payTerms){
        if(payTerms=='box'){
            $scope.getMlo();
            $scope.getSlot();
        }
    }
    $scope.getOptionId = function(option) {
        return option.id;
    };
    $scope.getTariffVoyage = function(sectorCode) {
        var serviceId=sectorCode;
        $http.get('app/agencyTariff/voyage?serviceID=' + serviceId ).success(function(datas) {
            $scope.voyageList = datas.voyageList;
         }).error(function(data) {
        
         });
          
    }; 
    
    $scope.getTariffPol = function() {
        $http.get('app/agencyTariff/pol').success(function(datas) {
            $scope.polList = datas.polList;
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.   
                $("#txtPOL").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        var polcode="";
                     /*  if($scope.AgencyTariffData.pols.length>0){   
                           angular.forEach($scope.AgencyTariffData.pols, function (item, key) {
                               if(polcode==""){
                                   polcode = item;
                               }else{
                                   polcode +=","+ item;
                               }       
                             //  $scope.AgencyTariffData.pol = polcode;
                           });                                  
                       }else{                              
                           //$scope.AgencyTariffData.pol = '';
                       }*/
                    }
                });
                $("#txtPOL").parent().find('.btn-group').addClass('p-l-15');
            }, 2, false);     
        }).error(function(data) {
        });
    }; 
    
    $scope.getTariffService = function() {
        $http.get('app/agencyTariff/service').success(function(datas) {
            $scope.serviceList = datas.serviceList;
        }).error(function(data) {
        });
    }; 
    $scope.getCommonFunction = function() {
        $http.get('app/agencyTariff/common').success(function(datas) {
            $scope.principalList=datas.principalList;   
            $scope.agentNameList = datas.agentNameList;
            console.log("agentNameList");
            console.log($scope.agentNameList);
            $scope.serviceList = datas.serviceList;
            $scope.currencyList = datas.currencyList;
            $scope.transhipmentCurrencyList = datas.currencyList; // NEWLY ADDED BY SUNDAR
        }).error(function(data) {
        });
    }; 
    $scope.getCommonFunction();
    $scope.getTariffCurrency = function() {
        $http.get('app/agencyTariff/currency').success(function(datas) {
            $scope.currencyList = datas.currencyList;
            $scope.transhipmentCurrencyList = datas.currencyList; // NEWLY ADDED BY SUNDAR
        }).error(function(data) {
        });
    }; 
  
    /***
     * Edit functionality
     */
    var agentCode= $state.params.agentCode;
    var agentNameCopy=$state.params.agentName;
    var editAgent=Boolean($state.params.editAgent);
    $scope.FetchingValues=function(){
        $http.post('app/agencyTariff/edit',agentCode).success(function(result) {
            debugger;
            $scope.AgencyTariffData=result;
             //$scope.AgencyTariffData.files=result.fileList;
            $scope.AgencyTariffData.agentName=agentNameCopy;
                if ($scope.AgencyTariffData.agreePeriod == 'd') {
                    document.getElementById('fromdate').style.display = 'block';
                    document.getElementById('todate').style.display = 'block';
                    document.getElementById('effectivedate').style.display = 'none';
                }
                else { 
                    document.getElementById('effectivedate').style.display = 'block';
                    document.getElementById('fromdate').style.display = 'none';
                    document.getElementById('todate').style.display = 'none';
                    }       
            $scope.polList=result.tempPolList;
            $("#txtPOL").multiselect('destroy');
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                $("#txtPOL").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        var polcode="";
                     /*  if($scope.AgencyTariffData.pols.length>0){   
                           angular.forEach($scope.AgencyTariffData.pols, function (item, key) {
                               if(polcode==""){
                                   polcode = item;
                               }else{
                                   polcode +=","+ item;
                               }       
                           //    $scope.AgencyTariffData.pol = polcode;
                           });                                  
                       }else{                              
                         //  $scope.AgencyTariffData.pol = '';
                       }*/
                    }
                });
                $("#txtPOL").parent().find('.btn-group').addClass('p-l-15');
            }, 2, false); 
            
            
            $scope.spclcustomer=result.spclcustomer;
            $("#txtMloAgent1").multiselect('destroy');
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                $("#txtMloAgent1").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        var polcode="";
                        var agentCode="";
                        if($scope.AgencyTariffData.spclcustomer.length>0){   
                            angular.forEach($scope.AgencyTariffData.spclcustomer, function (item, key) {
                                if(agentCode==""){
                                    agentCode = item;
                                }else{
                                    agentCode +=","+ item;
                                }       
                                $scope.AgencyTariffData.spclcustomerCodes = agentCode;
                            });                                  
                        }else{                              
                            $scope.AgencyTariffData.spclcustomerCodes = '';
                        }
                    }
                });
                $("#txtMloAgent1").parent().find('.btn-group').addClass('p-l-15');
            }, 2, false); 
            
            $scope.mloList=result.tempMloList;
            $("#txtMloAgent").multiselect('destroy');
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                $("#txtMloAgent").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        var agentCodes="";
                        if($scope.AgencyTariffData.customer.length>0){   
                            angular.forEach($scope.AgencyTariffData.customer, function (item, key) {
                                if(agentCodes==""){
                                    agentCodes = item;
                                }else{
                                    agentCodes +=","+ item;
                                }       
                                AgencyTariffData.customerCodes = agentCodes;
                            });                                  
                        }else{                              
                            AgencyTariffData.customerCodes = '';
                        }
                    }
                });
                $("#txtMloAgent").parent().find('.btn-group').addClass('p-l-15');
            }, 2, false); 
            
            $scope.slotList=result.tempSlotList;
            $("#txtSlotAgent").multiselect('destroy');
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                $("#txtSlotAgent").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        var polcode="";
                       /*if($scope.AgencyTariffData.pols.length>0){   
                           angular.forEach($scope.AgencyTariffData.pols, function (item, key) {
                               if(polcode==""){
                                   polcode = item;
                               }else{
                                   polcode +=","+ item;
                               }       
                             //  $scope.AgencyTariffData.pol = polcode;
                           });                                  
                       }else{                              
                          // $scope.AgencyTariffData.pol = '';
                       }*/
                    }
                });
                $("#txtSlotAgent").parent().find('.btn-group').addClass('p-l-15');
            }, 2, false);  
            var polDetails =$scope.AgencyTariffData.pols;
            var customerDetails =$scope.AgencyTariffData.customer;
            var slotDetails= $scope.AgencyTariffData.slot;
            
              if(result.paymentTerms != null){
              $scope.AgencyTariffData.paymentTerms=result.paymentTerms.trim();
              }else{
                  $scope.AgencyTariffData.paymentTerms="";
              }
              if(result.agencyFeePaymentBasis != null){
                  $scope.AgencyTariffData.agencyFeePaymentBasis=result.agencyFeePaymentBasis.trim();
              }else{
                  $scope.AgencyTariffData.agencyFeePaymentBasis="";
              }
            if(result.commissionPaymentBasis != null){
            $scope.AgencyTariffData.commissionPaymentBasis=result.commissionPaymentBasis.trim();
            }else{
                $scope.AgencyTariffData.commissionPaymentBasis="";
            }
            var noticePeriod=result.noticePeriodType;
            $scope.AgencyTariffData.noticePeriodType=noticePeriod.trim();
            $scope.AgencyTariffData.editFix=true;
            $scope.tempData= angular.copy($scope.AgencyTariffData);
        }).error(function(data) {

        });
    }
    $scope.onAddress= function(agentList) {
        var values = $scope.agentNameList;
        var log = [];
        angular.forEach(values, function(value, key) {
            if(value.id==agentList){
                $scope.AgencyTariffData.agentAddress=value.agentAddress;
            }
          }, log);
    };
    $scope.getTariffPol();
//    $scope.getTariffService();
//    $scope.getTariffCurrency();
//    $scope.getPrincipal();
    if(editAgent==true){
        $scope.FetchingValues();
    }
    $scope.$watch('AgencyTariffData.agentId', function(newValue, oldValue) {
        if(newValue != ''){
            $scope.onAddress($scope.AgencyTariffData.agentId);
        }
    });
    $scope.$watch('AgencyTariffData.service', function(newValue, oldValue) {
        if(newValue != ''){
            $scope.getTariffVoyage($scope.AgencyTariffData.service);
        }
    });
    
    $scope.cancelView=function(){
        $state.go('app.finance.controlscreen.tariff.agencytariff');
    }

});
app.controller('agencyTariffGenerate',function($scope, ngDialog, $rootScope, $http, $location,$injector,logger, utilsService, $state, sharedProperties, $window,$filter,$stateParams) {
    var tempData={};
    if(angular.fromJson($stateParams.agencyView) !=undefined){
        tempData=angular.fromJson($stateParams.agencyView);    
    }
    console.log(tempData)
    $scope.agencyGenerateTariff={
            principal:'',
            managingOffice:'',
            agentName:'',
            agentAddress:'',
            agreePeriod:'',
            companyName:'',
            companyAddress:'',
            location:'',
            pol:'',
            effectiveDate:'',
            fromDate:'',
            toDate:'',
            currency:'',
            transhipmentCurrency : '', // NEWLY ADDED BY SUNDAR
            importLadenSSF:'',
            commissionPaymentBasis:'',
            importEmptySSF:'',
            exportLadenSSF:'',
            exportEmptySSF:'',
            exportLadenNonSSF:'',
            exportEmptyNonSSF:'',
            importLadenNonSSF:'',
            spclexportLadenSSF:'',
            spclexportLadenNonSSF:'',
             spclexportEmptySSF:'',
             spclexportEmptyNonSSF:'',
             spclimportLandanSSF:'',
             spclimportLandanNonSSF:'',
             spclimportEmptySSF:'',
             spclimportEmptyNonSSF:'',
             slotKillImportSSF : '', // NEWLY ADDED BY SUNDAR
             slotKillImportNonSSF : '', // NEWLY ADDED BY SUNDAR
             slotKillExportSSF : '', // NEWLY ADDED BY SUNDAR
             slotKillExportNonSSF : '' // NEWLY ADDED BY SUNDAR
    }
    var currentDate = new Date();
    if(currentDate!=''&& currentDate !=null){
        $scope.agencyGenerateTariff.agreementDate=$filter('date')(currentDate, 'dd-MM-yyyy');
    }
    if(Object.keys(tempData).length>0){
       $scope.agencyGenerateTariff=tempData.agency;
        window.localStorage['tempData'] = JSON.stringify(tempData);
    } else{
        $scope.agencyGenerateTariff=(JSON.parse(localStorage.getItem('tempData'))).agency;
    }
    $scope.printDiv = function(divName) {
        var printContents = document.getElementById(divName).innerHTML;
        var popupWin = window.open('', '_blank', 'width=300,height=300');
        popupWin.document.open()
        popupWin.document.write('<html><head></head><body onload="window.print()">' + printContents + '</html>');
        popupWin.document.close();
      } 
    
});

app.controller('agencyTariffGenerateMOS', function($scope, ngDialog, $rootScope, $http, $location, $injector, logger, utilsService, $state, sharedProperties, $window, $filter, $stateParams) {

	$scope.agency = {
		principal: '',
		managingOffice: '',
		agentName: '',
		agentAddress: '',
		agreePeriod: '',
		companyName: '',
		companyAddress: '',
		location: '',
		pol: '',
		effectiveDate: '',
		fromDate: '',
		toDate: '',
		currency: '',
	};
	$scope.currentDate = new Date();
	if ($stateParams.agencyView) {
		try {
			var parsedData = JSON.parse($stateParams.agencyView);
			if (parsedData.agency) {
				$scope.agency = parsedData.agency;
			} else {
				$scope.agency = parsedData;
			}

			console.log("Agency Data Loaded:", $scope.agency);

		} catch (e) {
			console.error("Error parsing agency data:", e);
			logger.logError("Failed to load agency details.");
		}
	}

	$scope.printDiv = function() {
		$window.print();
	};

	$scope.cancel = function() {
		$state.go('app.finance.controlscreen.tariff.agencytariff');
	};

});
function demoFromHTML() {
    var pdf = new jsPDF();
    var specialElementHandlers = {
        // element with id of "bypass" - jQuery style selector
        '#bypassme': function (element, renderer) {
            // true = "handled elsewhere, bypass text extraction"
            return true
        }
    };
 
    // all coords and widths are in jsPDF instance's declared units
    // 'inches' in this case
    pdf.fromHTML(
    $('#agreementdiv').html(), // HTML string or DOM elem ref.
    15, // x coord
    15, { // y coord                       
        'width': 170, // max width of content on PDF
        'elementHandlers': specialElementHandlers
    });

//    function (dispose) {
//        // dispose: object with X, Y of the last line add to the PDF 
//        //          this allow the insertion of new lines after html
        pdf.save('AgencyTariffAgreement.pdf');
  //  }, margins);
}
