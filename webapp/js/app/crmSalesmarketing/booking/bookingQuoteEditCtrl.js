/*'use strict';*/
app.controller(
	'bookingEditRRRCtrl',
	function($scope, $timeout, $stateParams, $filter, $rootScope,
		$http, $location, logger, utilsService, $state,
		sharedProperties, $window, ngDialog, $interval,
		validationService, toaster, $controller, $injector, ListService) {

		$scope.showHRDetail = false;
		$scope.value = false;
		$scope.saveCount = 0;
		$scope.vesselList = [];
		$scope.voyageList = [];
		$scope.polList = [];
		$scope.podList = [];
		$scope.mloList = [];
		$scope.agentList = [];
		$scope.payerList = [];
		$scope.lineList = [];
		$scope.containerList = [];
		$scope.quotationList = [];
		$scope.destinationList = [];
		$scope.containerTypeList = [];
		$scope.agentPartyList = [];
		$scope.shipperList = [];
		$scope.consigneeList = [];
		$scope.fFrwdList = [];
		$scope.notifyPartyList = [];
		$scope.FACPartyList = [];
		$scope.irbPartyList = [];
		$scope.CHAList = [];
		$scope.stuffingList = [];
		$scope.licdList = $scope.mloList = [];
		$http.get($stateParams.tenantid + '/app/commonUtility/getCustomerName').success(function(data1) {
			$scope.containerTypeList = data1.containerTypeList;
		});[];
		$scope.rPolList = [];
		$scope.rPodList = [];
		$scope.dicdList = [];
		$scope.fromPortList = [];
		$scope.toPortList = [];
		$scope.rVesselList = [];
		$scope.rVoyageList = [];
		$scope.rSwitchPortList = [];
		$scope.rSwitchAgentList = [];
		$scope.statusList = [{
			id: 'Active',
			text: 'Active'
		}, {
			id: 'Inactive',
			text: 'Inactive'
		}];
		$scope.rThSlotList = [{
			id: 'Y',
			text: 'Y'
		}, {
			id: 'N',
			text: 'N'
		}];
		$scope.commodityList = [];
		$scope.freightList = [
			{ id: '1', text: 'Collect' },
			{ id: '2', text: 'Prepaid' },
			{ id: '3', text: 'Third Party Collect' },
			{ id: '4', text: 'Others' },
			{ id: '5', text: 'DTHC' },
			{ id: '6', text: 'Prepaid-CT' },
			{ id: '7', text: 'Third Party Prepaid' },

		];


		$scope.otherChargeList = [
			{ id: '1', text: 'Collect' },
			{ id: '2', text: 'Prepaid' },
			{ id: '3', text: 'Third Party Collect' },
			{ id: '4', text: 'Others' },
			{ id: '5', text: 'DTHC' },
			{ id: '6', text: 'Prepaid-CT' },
			{ id: '7', text: 'Third Party Prepaid' },

		];

		$scope.bookingTypeList = [
			{ id: '1', text: 'Direct' },
			{ id: '2', text: 'T/S-Thru-slot' },
			{ id: '3', text: 'T/S-SFS' },
			{ id: '4', text: 'Cross Trade T/S SFS' },
			{ id: '5', text: 'Nomination T/S SFS' },
			{ id: '6', text: 'Cross Trade Direct' },
			{ id: '7', text: 'Nomination Direct' },
 			{ id: '8', text: 'Cross Trade T/S Thru Slot' },
 			{ id: '9', text: 'Nomination T/S Thru Slot' },
 
		];

		
		/*$scope.bookingTypeList = [
		       {id: '1', text: 'Direct'},
		       {id: '2', text: 'T/S-Thru-slot'},
		       {id: '3', text: 'T/S-SFS'} ,
		       {id: '4', text: 'Cross Trade Direct'} ,
		       {id: '5', text: 'Cross Trade T/S Thru Slot'} ,
		       {id: '6', text: 'Cross Trade T/S SFS'} ,
		       {id: '7', text: 'Nomination Direct'} ,
		       {id: '8', text: 'Nomination T/S Thru Slot'} ,
		       {id: '9', text: 'Nomination T/S SFS'} 
	
		 ];*/

		$scope.LegType = [
			{ id: '1', text: '1' },
			{ id: '2', text: '2' },
			{ id: '3', text: '3' },
			{ id: '4', text: '4' }
		];


		$scope.cargoTypeList = [
			{ id: '1', text: 'COCO' },
			{ id: '2', text: 'Coir' }
		];
		
		 $scope.haulageTypeList=[ 
		        {id: 'MERCHANT HAULAGE', text: 'MERCHANT HAULAGE'},
		        {id: 'LINE HAULAGE', text: 'LINE HAULAGE'},
		        {id: 'EITHER', text: 'EITHER'}
		      ];
		   

		$scope.isEdit = false;
		$scope.bookViaQt = false;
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

		$scope.bookingData = {
			bookingId: '',
			bookingNo: '',
			bookingDate: today,
			origin: '',
			vessel: '',
			voyage: '',
			pol: '',
			sauFlag: '',
			customer: '',
			invtocustomer: '',
			invtocustomerName: '',
			customerName: '',
			pod: '',
			quotation: '',
			destination: '',
			service: 'COC',
			payer: '',
			line: '',
			agent: '',
			quotationDate: '',
			agentParty: '',
			leg: '1',
			pod1: '',
			pod2: '',
			pod3: '',
			shipper: '',
			consignee: '',
			fforwarder: '',
			notifyParty: '',
			facParty: '',
			irbParty: '',
			cha: '',
			stuffing: '',
			rLicd: '',
			rPol: '',
			rPod: '',
			rDicd: '',
			rSwitchAgent: '',
			rSwitchPort: '',
			carriageBy: '',
			freeDays: 0,
			polfreeDays: 0,
			croStatus: '',
			remarks: '',
			otCharge: '',
			freight: '',
			value: '',
			check: '',
			soc: false,
			haulageType:'',

			boxData: [],
			addchargeData: [],
			routingData: [],
			quotationDtl: [],
			frightTerms: '',
			bookingType: '1',
			otherCharge: '',
			portNetNo: '',
			bookingType2: '',
			bookingType3: '',
			bookingType4: '',

			stuffingLocation: '',
			agentbrn: '',
			shipperCode: '',
			shipperNamee: '',
			cfAgentCode: '',
			cfAgentName: '',
			haulierCode: '',
			haulierName: '',
			rotationNo: '',
			linecode: '',
			fportdDischarge: '',
			fportName: '',
			sportDischarge: '',
			sportName: '',
			finalDesti: '',
			finalPort: '',
			deliveyTerminal: '',
			exportReceive: '',
			expiryDate: '',
			mtyavailable: '',
			orgin: '',
			cnNo: '',
			etdsailDate: '',
			cutoffDate: '',
			etasailDate: '',
			exchangeRate: '',
			currency: '',
			connectvoyage: '',
			connectvessel: '',
			isemptyRepo: 'N',
			isRemarks: '',
			emptyRepo: '',
			depot: '',
			crovalidDate: '',
			hsCode: '',
			portgateinDate: '',
			vesselOperator: '',
			vesselService: '',
		};


		///CONSIGNEEE *************************************************************

		$scope.consignee = {
			consigneecode: '',
			blNo: '',
			consigname: '',
			consigaddress: '',
			consigcountry: '',
			consigtel: '',
			consigemail: '',
			consigtaxnumber: '',
			consigcustname: '',
			created_by: '',
			created_date: '',
			modified_by: '',
			modified_date: '',

		};

		$scope.consigneeAdd = function() {

			ngDialog.open({
				template: '/views/ConsigneeAddPage.jsp',
				scope: $scope,
				showClose: false
			});
		};

		$rootScope.cancelPopup = function() {
			ngDialog.close();
		};




		$http.post($stateParams.tenantid + '/app/commonUtility/getCountryListPortmaster').success(function(data) {

			$scope.countryList = data;

		});



		//Anbu

		$scope.userId = $('#empId').val();
		if ($scope.userId == 'SFS0001' || $scope.userId == 'SFS0004'  || $scope.userId == 'SFS0039'|| $scope.userId == 'SFS0041') {
			$scope.showHRDetail = true;
		}

		//

		//save
		$scope.saveConsignee = function(consignee, consigneeForm) {
			$http.post($stateParams.tenantid + '/api/consignee/create', $scope.consignee).success(function(result) {
				if (result.success) {
					logger.logSuccess("Consignee Added!");
					ngDialog.close();
					$scope.bookingData.consignee = result.consigneecode;
					$scope.isconsignee = true;

				} else {
					logger.logError("Consignee Name Already Exist!");
				}
				/*$http.get($stateParams.tenantid + '/app/commonUtility/getCustomerList').success(function(data) {
					if (data != null && data.length > 0) {
						$scope.consigneeList = data;
					}
				});*/
			});

		};

		$scope.resetConsignee = function() {
			$scope.consignee = {
				consigneecode: '',
				blNo: '',
				consigname: '',
				consigaddress: '',
				consigcountry: '',
				consigtel: '',
				consigemail: '',
				consigtaxnumber: '',
				consigcustname: '',
				created_by: '',
				created_date: '',
				modified_by: '',
				modified_date: '',

			};

		}

		//=======================================================================================================================			


		/*	
			$scope.doshow = false;
		
			$scope.accessRights = function(){
			$scope.empUserId=$('#empId').val();
			
			if($scope.empUserId =='SFS0004' ||  $scope.empUserId == 'SFS0001'){
				$scope.doshow = true;
			}else{
				$scope.doshow = false;
			}
			}
			$scope.accessRights();
			
			*/



	/*	$scope.$watchCollection('[bookingData.etdsailDate,bookingData.pol,bookingData.fpod,bookingData.vesselService,bookingData.dfFlag,bookingData.bookingType,bookingData.voyage]', function(newValue, oldValue) {
			if ($scope.bookingData.etdsailDate != null && $scope.bookingData.etdsailDate != '' && $scope.bookingData.etdsailDate != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.vesselService != null && $scope.bookingData.vesselService != '' && $scope.bookingData.vesselService != undefined && $scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined) {
				//if($scope.isEdit != true){
				if ($scope.bookingData.dfFlag == "No") {
					if ($scope.bookingData.bookingType == '1' || $scope.bookingData.bookingType == '6' || $scope.bookingData.bookingType == '7') {
						$http.post($stateParams.tenantid + '/app/booking/CheckValidRate?bookingDate=' + $scope.bookingData.etdsailDate + '&pol=' + $scope.bookingData.pol + '&fpod=' + $scope.bookingData.fpod + '&vesselService=' + $scope.bookingData.vesselService + '&bookingType=' + $scope.bookingData.bookingType + '&voyage='+$scope.bookingData.voyage).success(function(data) {
							if (data.bookingCount > 0) {
								$scope.checkvalid = false;
								$scope.slotOperatorList = data.slotOperatorList;
							 $scope.bookingData.vesselOperator = data.slotOperatorList[0].id;
							 
		 
								
								

							} else {
								$scope.checkvalid = true;
								logger.logError('No Valid Rate found for this port pair/Operator.Contact Capacity Executive to get rates field to proceed with booking !!');
								$scope.slotOperatorList = [];
							}

						});
					}


				}
				//}
			}
		});
		*/
		
		 
    		$scope.$watch('bookingData.voyage', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined)
			 {
				
					$http.post($stateParams.tenantid + '/app/booking/getVsloperator?voyage=' + newValue).success(function(data) 
						{
 							 $scope.slotOperatorList = data.slotOperatorList;
							 
						});
                  
			}
		})
    	


		
		
		$scope.$watchCollection('[bookingData.etdsailDate,bookingData.pol,bookingData.vesselService,bookingData.dfFlag,bookingData.bookingType,bookingData.bookingSlotTill,bookingData.vesselOperator]', function(newValue, oldValue) {
			if ($scope.bookingData.etdsailDate != null && $scope.bookingData.etdsailDate != '' && $scope.bookingData.etdsailDate != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.bookingSlotTill != null && $scope.bookingData.bookingSlotTill != '' && $scope.bookingData.bookingSlotTill != undefined
				&& $scope.bookingData.vesselService != null && $scope.bookingData.vesselService != '' && $scope.bookingData.vesselService != undefined
				&& $scope.bookingData.vesselOperator != null && $scope.bookingData.vesselOperator != '' && $scope.bookingData.vesselOperator != undefined) {
 

						$http.post($stateParams.tenantid + '/app/booking/CheckValidRate?bookingDate=' + $scope.bookingData.etdsailDate + '&pol=' + $scope.bookingData.pol + '&fpod=' + $scope.bookingData.bookingSlotTill + '&vesselService=' + $scope.bookingData.vesselService + '&operator=' + $scope.bookingData.vesselOperator+'&voyage=' +$scope.bookingData.voyage+'&bookingType=' +$scope.bookingData.bookingType).success(function(data) 
						{
							if (data.bookingCount > 0) {
								$scope.checkvalid = false;
  							} else {
								$scope.checkvalid = true;
								logger.logError('No Valid Rate found for this port pair/Operator.Contact Capacity Executive to get rates field to proceed with booking !!');
								$scope.bookingData.vesselOperator = "";
							}
						});
						
						
						
  			}
		});



 


		// GW added anbu

		$scope.$watch('bookingData.fpod', function(newValue, oldValue) {
			if ($scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined) {
                    $scope.checkSau();
				var str = $scope.bookingData.fpod;
				var res = [];
				var fpod;
				var fpodseq;
				res = str.split("-");
				fpod = res[0];
				fpodseq = [1];

				if ($scope.bookingData.fpod == 'THLCH' || $scope.bookingData.fpod == 'THLKR') {

					ngDialog.close();
					ngDialog.open({
						template: 'GWAlert',
						scope: $scope
					});


				}
			}
		})
		//


		$scope.$watch('bookingData.fpod', function(newValue, oldValue) {
			if ($scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined) {


				var str = $scope.bookingData.fpod;
				var res = [];
				var fpod;
				var fpodseq;
				res = str.split("-");
				fpod = res[0];
				fpodseq = [1];

				if ($scope.bookingData.fpod == 'BDCGP' || $scope.bookingData.fpod == 'CGPTCPA') {

					ngDialog.close();
					ngDialog.open({
						template: 'ChittagongBLAlert',
						scope: $scope
					});
					//logger.logError('1.Manifest must be sent 24 hours before departure of the vessel. 2.Consignee’s and Notify Party’s BIN# and VAT# No should be included in the B/L. 3. If shipment involves LOCAL freight forwarder, their AIN# should be included in B/L.');


				}
			}
		})


		$scope.CloseBLAlert = function() {

			// ngDialog.close();
			ngDialog.open({
				template: 'BLFeeDetail',
				///scope : $scope
			});
		}






		$scope.$watchCollection('[bookingData.fpod,bookingData.pod,bookingData.etasailDate]', function(newValue, oldValue) {

			if (
				$scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
				&& $scope.bookingData.etasailDate != null && $scope.bookingData.etasailDate != '' && $scope.bookingData.etasailDate != undefined
			) {


				var today = new Date();
				var dd = today.getDate();
				var mm = today.getMonth() + 1; //January is 0!

				var yyyy = today.getFullYear();
				if (dd < 10) {
					dd = '0' + dd;
				}
				if (mm < 10) {
					mm = '0' + mm;
				}

				var today = dd + '/' + mm + '/' + yyyy;
				var newdate = $scope.bookingData.etasailDate.split(" ");



				var dayDiff = (newdate[0]);

				$http.get($stateParams.tenantid + '/app/commonUtility/getConnectionVesselList1?fpod=' + $scope.bookingData.fpod + '&pod=' + $scope.bookingData.pod + '&etasailDate=' + dayDiff).success(function(data) {
					$scope.connectvesselList1 = data;


				})

			}


			if (
				$scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
				&& $scope.bookingData.etasailDate != null && $scope.bookingData.etasailDate != '' && $scope.bookingData.etasailDate != undefined
			) {


				var today = new Date();
				var dd = today.getDate();
				var mm = today.getMonth() + 1; //January is 0!

				var yyyy = today.getFullYear();
				if (dd < 10) {
					dd = '0' + dd;
				}
				if (mm < 10) {
					mm = '0' + mm;
				}

				var today = dd + '/' + mm + '/' + yyyy;
				var newdate = $scope.bookingData.etasailDate.split(" ");



				var dayDiff = (newdate[0]);

				$http.get($stateParams.tenantid + '/app/commonUtility/getConnectionVoyageList1?fpod=' + $scope.bookingData.fpod + '&pod=' + $scope.bookingData.pod + '&etasailDate=' + dayDiff).success(function(data) {
					$scope.connectvoyageList1 = data;


				})

			}






		});




		$scope.$watch('bookingData.connectvessel', function(newValue, oldValue) {
			if (newValue != null && newValue != '' && newValue != undefined) {
				$http.post($stateParams.tenantid + '/app/commonUtility/getVoyageListByVessel', newValue).success(function(data) {
					$scope.vesselListConnect = data;

				});



			}

		});


		$scope.$watchCollection('[bookingData.voyage,bookingData.pod,bookingData.fpod]', function(newValue, oldValue) {
			if ($scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined

			) {

				$http.post($stateParams.tenantid + '/app/booking/getVoyagebasedExpotConnectVoyageVessel?pot=' + $scope.bookingData.pod + '&fpod=' + $scope.bookingData.fpod).success(function(data) {
					$scope.bookingData.connectvessel = data.connectvessel;
				});

				$http.post($stateParams.tenantid + '/cim/transmonitor/getVoyagebasedExpotConnectVesselVoyage?pot=' + $scope.bookingData.pod + '&fpod=' + $scope.bookingData.fpod).success(function(data) {
					$scope.vesselListConnect1 = data;
				});

				//voyage List
				$http.post($stateParams.tenantid + '/cim/transmonitor/getVoyagebasedExpotConnectVessel?pot=' + $scope.bookingData.pod + '&fpod=' + $scope.bookingData.fpod).success(function(data) {
					$scope.vesselListConnect = data;
				});

			}
		});





		$scope.$watch('bookingData.connectvessel', function(newValue, oldValue) {
			if ($scope.bookingData.connectvessel != null && $scope.bookingData.connectvessel != '' && $scope.bookingData.connectvessel != undefined) {
				$http.post($stateParams.tenantid + '/app/booking/getConnectVoyage?connectvessel=' + $scope.bookingData.connectvessel).success(function(data) {

					$scope.bookingData.connectvoyage = data.connectvoyage;

				});



			}

		});





		$scope.$watch('bookingData.connectvesselEdit', function(newValue, oldValue) {
			if ($scope.bookingData.connectvesselEdit != null && $scope.bookingData.connectvesselEdit != '' && $scope.bookingData.connectvesselEdit != undefined


			) {

				$http.post($stateParams.tenantid + '/cim/transmonitor/getConnectVoyageEdit?connectvesselEdit=' + $scope.bookingData.connectvesselEdit).success(function(data) {
					$scope.vesselListConnect = data;
				});

			}

		});



		$scope.checkPortNet = false;
		$scope.$watch('bookingData.pol', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				var str = $scope.bookingData.pol;
				var rescc = [];
				var ccPol;
				var ccPolseq;
				rescc = str.split("-");
				ccPol = rescc[0];
				ccPolseq = [1];

				if (ccPol.substring(0, 2) == 'SG' || ccPol.substring(0, 2) == 'SI') {
					$scope.checkPortNet = true;
				} else {
					$scope.checkPortNet = false;
				}

			}

		});



		//Anbu


		//


		/*$scope.$watch('bookingData.pod', function(newValue, oldValue) {

			if (newValue != null && newValue != undefined && newValue != '') {
				$scope.bookingData.pod = newValue;
				var str = $scope.bookingData.pod;
				var res = [];
				var pod;
				var podseq;
				res = str.split("-");
				pod = res[0];
				podseq = res[1];

				if (pod == "MYNPM" || pod == "PKGTNPM") {
					if ($scope.isEdit == false) {
						ngDialog.close();
						ngDialog.open({
							template: 'AlertpopModal',
							scope: $scope
						});
						$scope.bookingData.pod = "";
					}

				}


			}


		});

	$scope.$watch('bookingData.pod', function(newValue, oldValue) {

			if (newValue != null && newValue != undefined && newValue != '') {
				$scope.bookingData.pod = newValue;
				var str = $scope.bookingData.pod;
				var res = [];
				var pod;
				var podseq;
				res = str.split("-");
				pod = res[0];
				podseq = res[1];

				if (pod == "MYNPM" || pod == "PKGTNPM") {
					if ($scope.isEdit == false) {
						ngDialog.close();
						ngDialog.open({
							template: 'AlertpopModal',
							scope: $scope
						});
						$scope.bookingData.pod = "";
					}

				}


			}


		});*/

		$scope.checkSau = function() {
			$http.post($stateParams.tenantid + '/app/booking/checkSaudiPort', $scope.bookingData).success(function(data) {
				
				if ($scope.isEdit == false)
					{
				if (data.sauPortcheck == true) {
					ngDialog.close();
					ngDialog.open({
						template: 'Saupop',
						scope: $scope
					});
					data.sauPortcheck = false;

				}
			}
				data.sauPortcheck  = ""

			})
		}





		$scope.$watch('bookingData.pol', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {


				if ($scope.isEdit == false)
					if ($scope.bookingData.pol == $scope.bookingData.pol) {
						if ($scope.isEdit == false)


							ngDialog.close();
						ngDialog.open({
							template: 'vesselTimingPop',
							scope: $scope
						});
					}
			}




		});

		$http.post($stateParams.tenantid + '/app/commonUtility/getServiceOperator').success(function(data) {

			$scope.serviceList = data;


		});





		$scope.$watch('bookingData.pol', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.get($stateParams.tenantid + '/app/commonUtility/getporttogetDepot?pol=' + $scope.bookingData.pol).success(function(data) {
					$scope.portisoList = data;


				});

				$http.get($stateParams.tenantid + '/cim/transmonitor/getOriginList?pol=' + $scope.bookingData.pol).success(function(data) {
					$scope.originNewList = data;


				});
			}

		});



		$scope.$watch('bookingData.fpod', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.get($stateParams.tenantid + '/cim/transmonitor/getDestinationList?fpod=' + $scope.bookingData.fpod).success(function(data) {
					$scope.finalDestList = data;

				});
			}

		});

		//Anbu Place of Delivery/Final Destination(Terminal)

		$scope.$watch('bookingData.destination', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.get($stateParams.tenantid + '/app/commonUtility/getDestTerminalList?destination=' + $scope.bookingData.destination).success(function(data) {
					$scope.terminalList = data;

				});
			}

		});

		//

		$scope.viewVesselTime = function(rowid, port) {


			var str = port;
			var res = [];
			var pol;
			var polseq;
			res = str.split("-");
			pol = res[0];
			polseq = res[1]

			window.open('/#/swifly/documentation/evn/vesseltiming/add?voyageId=' + rowid + '&portseq=' + polseq + '&port=' + pol);



		}







		$scope.$watchCollection('[bookingData.voyage,bookingData.pol]', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
			) {

				$http.post($stateParams.tenantid + '/app/booking/getSailing?voyage=' + $scope.bookingData.voyage + '&pol=' + $scope.bookingData.pol).success(function(data) {
					$scope.bookingData.etasailDate = data.etasailDate;
					$scope.bookingData.etdsailDate = data.etdsailDate;
					$scope.bookingData.cutoffDate = data.cutoffDate;
//					$scope.bookingData.etasaileditDate = data.etasailDate;
//					$scope.bookingData.etdsaileditDate = data.etdsailDate;
//					$scope.bookingData.cutoffDateedit = data.cutoffDate;

				});

			}
		});


		$scope.$watch('bookingData.voyage', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined


			)
				if ($scope.isEdit == true) {
					$http.post($stateParams.tenantid + '/app/booking/getSailing?voyage=' + $scope.bookingData.voyage + '&pol=' + $scope.bookingData.pol).success(function(data) {

						$scope.bookingData.etasaileditDate = data.etasailDate;
						$scope.bookingData.etdsaileditDate = data.etdsailDate;
						$scope.bookingData.cutoffDateedit = data.cutoffDate;
					});
				}

		});


		$scope.$watch('bookingData.pol', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
			)

				if ($scope.isEdit == true) {
					$http.post($stateParams.tenantid + '/app/booking/getSailing?voyage=' + $scope.bookingData.voyage + '&pol=' + $scope.bookingData.pol).success(function(data) {

						$scope.bookingData.etasaileditDate = data.etasailDate;
						$scope.bookingData.etdsaileditDate = data.etdsailDate;
						$scope.bookingData.cutoffDateedit = data.cutoffDate;
					});
				}

		});



		$scope.$watchCollection('[bookingData.vessel,bookingData.voyage]', function(newValue, oldValue) {
			if ($scope.bookingData.vessel != null && $scope.bookingData.vessel != '' && $scope.bookingData.vessel != undefined
				&& $scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined


			) {

				$http.post($stateParams.tenantid + '/app/booking/getVesselService?vessel=' + $scope.bookingData.vessel + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
					$scope.bookingData.vesselService = data.vesselService;
				});



				/*  $http.post($stateParams.tenantid+ '/app/booking/getVesselOperator?vessel='+$scope.bookingData.vessel+'&voyage='+$scope.bookingData.voyage).success(function(data) {
				  $scope.bookingData.vesselOperator	 = data.vesselOperator;
				  });*/

				$http.post($stateParams.tenantid + '/app/booking/getVesselServiceDf?vessel=' + $scope.bookingData.vessel + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
					$scope.bookingData.dfFlag = data.dfFlag;
				});

			}
		});



		$scope.$watch('bookingData.cutoffDate', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {

				var momentDate1 = $scope.bookingData.cutoffDate.split(" ");
				var momentDate = momentDate1[0].split("/");


				var cutdate = new Date(
					momentDate[2],
					momentDate[1] - 1,
					momentDate[0]);

				var dd = cutdate.getDate() - 3;
				var mm = cutdate.getMonth() + 1;

				var yyyy = cutdate.getFullYear();
				if (dd < 10) {
					dd = '0' + dd
				}
				if (mm < 10) {
					mm = '0' + mm
				}
				var cutdate = dd + '/' + mm + '/' + yyyy;

				cutdate = cutdate + " " + momentDate1[1];
				$scope.bookingData.portgateinDate = cutdate;

			}

		});













		$http.post($stateParams.tenantid + '/api/containerLeaseAgreementType/dropDownList').success(function(data) {

			$scope.currency = data.listCurrencyList;


		});

		$scope.$watch('bookingData.customer', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.post($stateParams.tenantid + '/app/booking/getCurrency?customer=' + $scope.bookingData.customer).success(function(data) {
					$scope.bookingData.exchangeRate = data.exchangeRate;
					$scope.bookingData.currency = data.currency;

				});
			}

		});

		$scope.ViewFlag = $location.search().ViewFlag;
		if ($scope.ViewFlag == undefined || $scope.ViewFlag == null || $scope.ViewFlag == "") {
			$scope.ViewFlag = false;
		}
		$scope.$watchCollection('[bookingData.voyage,bookingData.bookingType]', function(newValue, oldValue) {


			if ($scope.bookingData.bookingType == '1' || $scope.bookingData.bookingType == '6' || $scope.bookingData.bookingType == '7') {
				if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != undefined && $scope.bookingData.voyage != '') {

					if ($scope.isEdit == false) {


						// $http.post($stateParams.tenantid+ '/app/commonUtility/getPortListByNextVoyage',$scope.bookingData.voyage).success(function(data) {

						$http.post($stateParams.tenantid + '/app/commonUtility/getPortListByVoyage', $scope.bookingData.voyage).success(function(data) {
							$scope.fpodList = data;
						})

					}
				}


				if ($scope.isEdit == true) {

					$http.get($stateParams.tenantid + '/app/commonUtility/getonlyfpod?fpod=' + $scope.bookingData.fpod + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
						$scope.fpodList = data;
					})

				}


				$http.get($stateParams.tenantid + '/app/commonUtility/getPortDepot').success(function(data) {
					$scope.rPodList = data.commonUtilityBean;

				});

				$scope.bookingData.leg = '1';

			} else {

				var str = $scope.bookingData.pod;
				if ($scope.bookingData.pod != null && $scope.bookingData.pod != undefined && $scope.bookingData.pod != '') {
					var res = [];
					var pod;
					var podseq;

					res = str.split("-");
					pod = res[0];
					podseq = res[1];

				}

				var str = $scope.bookingData.fpod;
				if ($scope.bookingData.fpod != null && $scope.bookingData.fpod != undefined && $scope.bookingData.fpod != '') {

					var res = [];
					var fpod;
					var fpodseq;
					res = str.split("-");
					fpod = res[0];
					fpodseq = res[1];
				}
				if (fpod == pod) {
					$scope.bookingData.fpod = "";
					$scope.bookingData.pod = "";
				}

				if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != undefined && $scope.bookingData.voyage != '') {
					if ($scope.isEdit == false) {



						$http.post($stateParams.tenantid + '/app/commonUtility/getPortListByVoyageNew', $scope.bookingData.voyage).success(function(data) {

							// $http.post($stateParams.tenantid+ '/app/commonUtility/getPortListByNextVoyage',$scope.bookingData.voyage).success(function(data) {
							$scope.rPodList = data;

						})
					}

					if ($scope.isEdit == true) {

						$http.get($stateParams.tenantid + '/app/commonUtility/getonlyPod?pod=' + $scope.bookingData.pod + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
							$scope.rPodList = data;

						})
					}

				}


				$http.get($stateParams.tenantid + '/app/commonUtility/getPortDepotOnlyTSHubs').success(function(data) {
					$scope.potlegList = data.commonUtilityBean;
				});


				if ($scope.isEdit == false) {

					//	  $http.get($stateParams.tenantid+ '/app/commonUtility/getPortDepot').success(function(data) {

					$http.get($stateParams.tenantid + '/app/commonUtility/getPortnotDepot').success(function(data) {

						$scope.fpodList = data.commonUtilityBean;
					});
				}



				if ($scope.isEdit == true) {

					$http.get($stateParams.tenantid + '/app/commonUtility/getonlyfpodtranshipment?fpod=' + $scope.bookingData.fpod + '&voyage=' + $scope.bookingData.voyage).success(function(data) {

						$scope.fpodList = data;
					});

				}
			}

		});












		/*	  $http.get($stateParams.tenantid+ '/app/commonUtility/getPortDepot').success(function(data) {
					$scope.finalDestList = data.commonUtilityBean;
		
				});*/

		/*    $scope.$watch('bookingData.pol', function(newValue, oldValue) {
				  if(newValue!=null && newValue!=undefined && newValue != '')
					var mtychk = $scope.bookingData.pol.split("-");
					$scope.mtyavailable = mtychk[0];
				  {
					  $http.post($stateParams.tenantid+ '/app/booking/getBookingemptyCost',$scope.mtyavailable).success(function(data) {
							 $scope.bookingData.cnNo= data.cnNo;
					  });
				  }
				 
				});
			*/



		$scope.display_limit = 50;

		$scope.increaseLimit = function() {
			if ($scope.display_limit < $scope.yearListVal.length) {
				$scope.display_limit += 50;
			}
		};
		$scope.logValidExgRateErrorMessage = "";


		;
		var generalObj = angular.copy($scope.bookingData, generalObj);
		var listVariable = Object.keys(generalObj);



		$scope.$watchCollection('bookingData', function(newVal, oldVal) {
			if (newVal != undefined) {
				var userSelected = $scope.getValueForSelect(listVariable, newVal, oldVal);
				if (angular.isDefined(userSelected)) {
					$scope.selectedDropDown(userSelected);
				}
			}
		}, true);



		$scope.getValueForSelect = function(listVariable, newValObj, oldValObj) {
			var singleDeclaredvariable = null;
			angular.forEach(listVariable, function(value) {
				if (newValObj[value] != oldValObj[value])
					singleDeclaredvariable = value;
			});
			return singleDeclaredvariable;
		}




		//$scope.isFeederCompanyCurrency=false;
		$scope.selectedDropDown = function(userSelected) {
			switch (userSelected) {
				case 'MloName':
					if ($scope.bookingData.mtyavailable == 'PFOR0004' ||
						$scope.bookingData.mtyavailable == 'PWAN0002') {
						$scope.bookingData.CurrencyCode = 'AED';
						$scope.bookingData.CurrencyName = 'AED';
						$scope.bookingData.ExchangeRate = 3.685;
						$scope.bookingData.fromCurrency = 3.660;
						$scope.bookingData.toCurrency = 3.686;
					} else if ($scope.bookingData.mtyavailable == 'PEVE0002' ||
						$scope.bookingData.mtyavailable == 'PUNI0027') {
						$scope.bookingData.CurrencyCode = 'AED';
						$scope.bookingData.CurrencyName = 'AED';
						$scope.bookingData.ExchangeRate = 3.67;
						$scope.bookingData.fromCurrency = 3.660;
						$scope.bookingData.toCurrency = 3.686;
					} else if ($scope.bookingData.mtyavailable == 'PACE0001') {
						$scope.bookingData.CurrencyCode = 'AED';
						$scope.bookingData.CurrencyName = 'AED';
						$scope.bookingData.ExchangeRate = 3.68;
						$scope.bookingData.fromCurrency = 3.660;
						$scope.bookingData.toCurrency = 3.686;
					}
					else {
						var index = $scope.getIndex($scope.emptyList, $scope.bookingData.mtyavailable);
						if (index != undefined) {

							$scope.bookingData.pol = $scope.mloList[index].CurrencyCode;
							$scope.bookingData.CurrencyName = $scope.mloList[index].CurrencyCode;
							if ($scope.sailingDate != '' && $scope.sailingDate != undefined) {
								$http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode=' + $scope.bookingData.CurrencyCode + '&sailingDate=' + $scope.sailingDate).success(function(data) {
									//$scope.bookingData.ExchangeRate=data;    
									;

									if (data.exchangeRate == '' || data.exchangeRate == null || data.exchangeRate == undefined) {
										$http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.bookingData.CurrencyCode).success(function(data) {
											//$scope.bookingData.ExchangeRate=data;    
											;
											$scope.bookingData.ExchangeRate = data.exchangeRate;
											$scope.bookingData.fromCurrency = data.fromCurrency;
											$scope.bookingData.toCurrency = data.toCurrency;
										}).error(function(data) {
										});
									}
									else {
										//$scope.bookingData.ExchangeRate=data;                            
										$scope.bookingData.ExchangeRate = data.exchangeRate;
										$scope.bookingData.fromCurrency = data.fromCurrency;
										$scope.bookingData.toCurrency = data.toCurrency;
										$scope.exchagerateGIhdr($scope.bookingData.ExchangeRate);
									}

								}).error(function(data) {
								});
							} else {
								$http.get('app/commonUtility/getExchangeRateWithCurrencyByMaxDate?currencyCode=' + $scope.bookingData.CurrencyCode).success(function(data) {
									//$scope.bookingData.ExchangeRate=data;    
									;
									$scope.bookingData.ExchangeRate = data.exchangeRate;
									$scope.bookingData.fromCurrency = data.fromCurrency;
									$scope.bookingData.toCurrency = data.toCurrency;
								}).error(function(data) {
								});
							}

						}
					}

					break;




				case 'pol':

					var mtychk = $scope.bookingData.pol.split("-");
					$scope.mtyavailable = mtychk[0];
					$scope.dataList = ListService.getMloList($scope.mtyavailable);
					$scope.dataList.then(function(mloLists) {
						$scope.emptyList = mloLists;
						;
					});

					break;


			}
		}





		/*
							   $scope.viewRow = function(customer) {
									
									$location.url($stateParams.tenantid+'/customer/View?custCode='+customer)
							   
						
							   }
						 
						 */





		$scope.viewRow = function(customer) {

			$window.open('/#/swifly/customer/View?custCode=' + customer);


		};



		$scope.viewQuotation = function(quotation) {

			//$window.open('/#/swifly/customer/View?custCode='+customer);
			$window.open('/#/swifly/master/inventory/ratequotation/view?ratequotationNo=' + quotation);


		};














		$scope.fetch = function(pol) {

			var mtychk = $scope.bookingData.pol.split("-");
			$scope.mtyavailable = mtychk[0];

			var mtychk = $scope.bookingData.orgin.split("-");
			$scope.mtyavailable1 = mtychk[0];

			if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.orgin != null && $scope.bookingData.orgin != '' && $scope.bookingData.orgin != undefined

			)


				$http.post($stateParams.tenantid + '/app/booking/getMtyAvailable?pol=' + $scope.bookingData.pol + '&orgin=' + $scope.bookingData.orgin).success(function(datas) {

					if ($scope.bookingData.pol != '') {
						if ($scope.bookingData.orgin != '') {

							if (datas.success == true) {

								if (datas.sealdtl.length > 0) {

									$scope.bookingData.popUpDtl = datas.sealdtl;
									ngDialog.close();
									ngDialog.open({
										template: 'views/operation/gateOut/bookingmty',
										scope: $scope,
										closeByEscape: true
									});


								} else {

									logger.logError("Containers not available in selected Depot");

								}



							} else {
								logger.logError("Error in Fetch");
							}

						}
						else {
							logger.logError("Please select  Origin");
						}

					}
					else {
						logger.logError("Please select  POL");
					}
				}).error(function(data) {
					logger.logError("Please try again");
				});

		}








		$scope.$watchCollection('[bookingData.pol,bookingData.pod]', function(newValue, oldValue) {
			if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
			) {

				if ($scope.bookingData.pol == $scope.bookingData.pod) {
					logger.logError('POL and POT should be different!');
					$scope.bookingData.pol = '';
					$scope.bookingData.pod = '';
				}

			}
		});








		$scope.$watchCollection('[bookingData.pol,bookingData.fpod]', function(newValue, oldValue) {
			if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
			) {

				if ($scope.ViewFlag == false)

					var str = $scope.bookingData.pol;
				var res = [];
				var pol;
				var polseq;
				res = str.split("-");
				pol = res[0];
				polseq = res[1];



				var str = $scope.bookingData.fpod;
				var res = [];
				var fpod;
				var fpodseq;
				res = str.split("-");
				fpod = res[0];
				fpodseq = res[1];

				if (Number(polseq) >= Number(fpodseq)) {
					logger.logError('FPOD Sequence should be greater than POL Sequence!');

				}

			}
		});




		$scope.$watchCollection('[bookingData.pol,bookingData.pod]', function(newValue, oldValue) {
			if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
			) {



				if ($scope.ViewFlag == false)
					var str = $scope.bookingData.pol;
				var res = [];
				var pol;
				var polseq;
				res = str.split("-");
				pol = res[0];
				polseq = res[1];



				var str = $scope.bookingData.pod;
				var res = [];
				var pod;
				var podseq;
				res = str.split("-");
				pod = res[0];
				podseq = res[1];

				if (Number(polseq) >= Number(podseq)) {
					logger.logError('POD Sequence should be greater than POL Sequence!');

				}

			}
		});


		$scope.$watchCollection('[bookingData.pod,bookingData.destination]', function(newValue, oldValue) {
			if ($scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
				&& $scope.bookingData.destination != null && $scope.bookingData.destination != '' && $scope.bookingData.destination != undefined
			) {
				if (!$scope.isEdit) {
					var str = $scope.bookingData.pod;
					var res = [];
					var pod;
					var podseq;
					res = str.split("-");
					pod = res[0];
					podseq = [1];

					if (pod == $scope.bookingData.destination) {
						$scope.bookingData.bookingType = '1';
					}
					/* else{
							 $scope.bookingData.bookingType ='2';
						 }*/
				}
			}
		});

		$scope.legCheckpod1 = true;
		$scope.legCheckpod2 = true;
		$scope.legCheckpod11 = true;
		$scope.legCheckpod33 = true;
		$scope.legCheckpod33 = true;
		$scope.legCheckpod44 = true;

		$scope.$watch('bookingData.leg', function(newValue, oldValue) {
			if ($scope.bookingData.leg != null && $scope.bookingData.leg != '' && $scope.bookingData.leg != undefined) {
				if ($scope.bookingData.leg == '1') {
					$scope.legCheckpod1 = true;
					$scope.legCheckpod11 = true;
					$scope.legCheckpod33 = true;
					$scope.legCheckpod44 = true;
					$scope.legCheckpod2 = true;
					$scope.legCheckpod3 = true;
					$scope.bookingData.pod1 = '';
					$scope.bookingData.pod2 = '';
					$scope.bookingData.pod3 = '';
				} else if ($scope.bookingData.leg == '2') {
					$scope.legCheckpod1 = false;
					$scope.legCheckpod11 = false;
				} else if ($scope.bookingData.leg == '3') {
					$scope.legCheckpod1 = false;
					$scope.legCheckpod11 = false;
					$scope.legCheckpod2 = false;
					$scope.legCheckpod33 = false;

				}
				else if ($scope.bookingData.leg == '4') {
					$scope.legCheckpod1 = false;
					$scope.legCheckpod11 = false;
					$scope.legCheckpod2 = false;
					$scope.legCheckpod33 = false;
					$scope.legCheckpod3 = false;
					$scope.legCheckpod44 = false;

				}
				else {
					$scope.legCheck = false;

				}

			}
		})

		$scope.$watch('bookingData.pod1', function(newValue, oldValue) {
			if ($scope.bookingData.pod1 != null && $scope.bookingData.pod1 != '' && $scope.bookingData.pod1 != undefined) {
				if ($scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined) {
					var str = $scope.bookingData.pod;
					var res = [];
					var pod;
					var podseq;
					res = str.split("-");
					pod = res[0];
					podseq = [1];

				}

				if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined) {
					var str = $scope.bookingData.pol;
					var res = [];
					var pol;
					var polseq;
					res = str.split("-");
					pol = res[0];
					polseq = [1];
				}


				if (pod == $scope.bookingData.pod1) {
					logger.logError('POD and POD1 should be different!');
					$scope.bookingData.pod1 = '';
				} else if (pol == $scope.bookingData.pod1) {
					logger.logError('POL and POD1 should be different!');
					$scope.bookingData.pod1 = '';
				} else if ($scope.bookingData.destination == $scope.bookingData.pod1) {
					logger.logError('Final Destination and POD1 should be different!');
					$scope.bookingData.destination = '';
				} else if ($scope.bookingData.pod2 == $scope.bookingData.pod1) {
					logger.logError('POD1 and POD2 should be different!');
					$scope.bookingData.pod1 = '';
				}



			}
		})


		$scope.$watch('bookingData.pod2', function(newValue, oldValue) {
			if ($scope.bookingData.pod2 != null && $scope.bookingData.pod2 != '' && $scope.bookingData.pod2 != undefined) {
				if ($scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined) {
					var str = $scope.bookingData.pod;
					var res = [];
					var pod;
					var podseq;
					res = str.split("-");
					pod = res[0];
					podseq = [1];

				}

				if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined) {
					var str = $scope.bookingData.pol;
					var res = [];
					var pol;
					var polseq;
					res = str.split("-");
					pol = res[0];
					polseq = [1];
				}


				if ($scope.bookingData.pod1 == $scope.bookingData.pod2) {
					logger.logError('POD1 and POD2 should be different!');
					$scope.bookingData.pod2 = '';
				} else if (pol == $scope.bookingData.pod2) {
					logger.logError('POL and POD2 should be different!');
					$scope.bookingData.pod2 = '';
				} else if (pod == $scope.bookingData.pod2) {
					logger.logError('POD and POD2 should be different!');
					$scope.bookingData.pod2 = '';
				} else if ($scope.bookingData.destination == $scope.bookingData.pod2) {
					logger.logError('Final Destination and POD2 should be different!');
					$scope.bookingData.pod2 = '';
				}
			}
		})




		/* $scope.$watch('bookingData.fpod', function(newValue, oldValue) {
			  if($scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined ){
				 
				
					  if($scope.bookingData.pod1 == $scope.bookingData.fpod){
							 logger.logError('POD1 and FPOD should be different!');
							 $scope.bookingData.fpod ='';
						 }else if ($scope.bookingData.fpod == $scope.bookingData.pod2)
						 {
							 logger.logError('POD2 and FPOD should be different!');
							 $scope.bookingData.fpod ='';
						 } 
			  }
		})*/



		$http.get($stateParams.tenantid + '/app/commonUtility/getVesselList').success(function(data) {
			$scope.vesselList = data;
		});



		//						$http.get($stateParams.tenantid+ '/app/commonUtility/getTerminalList').success(function(data) {
		//							$scope.terminalList = data;
		//						});
		//						 


		$http.get($stateParams.tenantid + '/app/commonUtility/gettempList').success(function(data) {
			$scope.tempList = data;
		});


		//					 if($scope.isEdit == false){
		$http.get($stateParams.tenantid + '/app/commonUtility/getEmptyRepoList').success(function(data) {
			$scope.repoList = data;
		});
		//					 }
		//					 else if($scope.isEdit == true){
		//						 $http.get($stateParams.tenantid+ '/app/commonUtility/getEmptyRepoListedit').success(function(data) {
		//								$scope.repoList = data;
		//							}); 
		//					 }




		$http.get($stateParams.tenantid + '/app/commonUtility/getVesselList').success(function(data) {
			$scope.connectvesselList = data;
		});


		$scope.$watch('bookingData.voyage', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit == false) {

					//$http.post($stateParams.tenantid+ '/app/commonUtility/getPortListByVoyage',newValue).success(function(data) {

					$http.post($stateParams.tenantid + '/app/commonUtility/getPortListByNextVoyage', newValue).success(function(data) {
						$scope.polList = data;
					})
				}

				if ($scope.isEdit == true) {
					$http.get($stateParams.tenantid + '/app/commonUtility/getonlyPol?pol=' + $scope.bookingData.pol + '&voyage=' + $scope.bookingData.voyage).success(function(data) {

						$scope.polList = data;
					})
				}

				$http.post($stateParams.tenantid + '/app/commonUtility/getPortListByVoyage', newValue).success(function(data11) {
					$scope.podList = data11;
				})




			}
		})





		$http.get($stateParams.tenantid + '/app/commonUtility/getPort').success(function(data) {
			$scope.rPolList = data.commonUtilityBean;
			//$scope.rPodList = data.commonUtilityBean;
			$scope.destinationList = data.commonUtilityBean;
			$scope.licdList = data.commonUtilityBean;
			$scope.dicdList = data.commonUtilityBean;
			$scope.fromPortList = data.commonUtilityBean;
			$scope.toPortList = data.commonUtilityBean;
			$scope.rSwitchPortList = data.commonUtilityBean;
		});
 

		$http.post($stateParams.tenantid + '/app/dashboard/getUserObj').success(function(datas) {

			$scope.userDetails = datas;
			//alert($scope.userDetails.userId);
		}).error(function(datas) {
		});



		$http.get($stateParams.tenantid + '/app/commonUtility/getshipConsigneeList').success(function(data1) {
			$scope.mloList = data1;
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getCommodityList').success(function(data) {
			if (data != null && data.length > 0) {
				$scope.commodityList = data;
			}
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getVendorList').success(function(data) {
			if (data != null && data.length > 0) {
				$scope.agentList = data;
			}
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getContainerTypeList').success(function(data1) {
			$scope.containerTypeList = data1.containerTypeList;
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getPayerList').success(function(data) {
			if (data != null && data.length > 0) {
				$scope.payerList = data;
			}
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getStuffingList').success(function(data) {
			if (data != null && data.length > 0) {
				$scope.stuffingList = data;
			}
		});
		$scope.BLFlag = false;
		$scope.CROStatus = $location.search().croStatus;
		$scope.BLStatus = $location.search().blStatus;
		if ($scope.BLStatus != null && $scope.BLStatus != "" && $scope.BLStatus != undefined) {
			if ($scope.BLStatus == 'Pending') {
				$scope.BLFlag = false;


			} else {
				$scope.BLFlag = true;
			}

		}

		$scope.editBooking = function(bookingNo, croStatus) {

			$scope.mloList = [];
			$scope.shipperList = [];
			$scope.consigneeList = [];
			$scope.fFrwdList = [];
			$scope.notifyPartyList = [];
			/*var obj ={
					"condition" : "select distinct unnest(ARRAY[customer,shipper,consignee,fforwarder,notify_party]) from booking where booking_no ='"+bookingNo+"'"
			}
			$http.post($stateParams.tenantid+ '/app/commonUtility/getCustomerListFilter',obj).success(function(data1) {
				$scope.mloList = data1;
				$scope.shipperList = data1;
				$scope.consigneeList = data1;
				$scope.fFrwdList = data1;
				$scope.notifyPartyList = data1;
			});*/

//priya
			$http.post($stateParams.tenantid + '/app/booking/getdataForRRRChange', bookingNo).success(function(data) {
				$scope.bookingData = data.bookingBean;

				if (data.bookingBean.freight == '1') {
					$scope.frightTerms = "Collect";
				} else if (data.bookingBean.freight == '2') {
					$scope.frightTerms = "Prepaid";
				} else if (data.bookingBean.freight == '3') {
					$scope.frightTerms = "Third Party Collect";
				} else {
					$scope.frightTerms = "";
				}
				if (data.bookingBean.otCharge == '1') {
					$scope.otherCharge = "Collect";
				} else if (data.bookingBean.otCharge == '2') {
					$scope.otherCharge = "Prepaid";
				} else if (data.bookingBean.otCharge == '3') {
					$scope.otherCharge = "Third Party Collect";
				} else {
					$scope.otherCharge = "";
				}
				if (data.bookingBean.bookingType == '1') {
					$scope.bookingType = "Collect";
				} else if (data.bookingBean.bookingType == '2') {
					$scope.bookingType = "Prepaid";
				} else if (data.bookingBean.bookingType == '3') {
					$scope.bookingType = "Third Party Collect";
				} else {
					$scope.bookingType = "";
				}
				
				$scope.prevquoteNo = $scope.bookingData.quotation;


				//  pol Split 
				var polvalid = $scope.bookingData.pol.split("-");
				$scope.polcheck = polvalid[0];
 	 
/*
				if (data.bookingBean.freight == '1') {
					$scope.frightTerms = "Collect";
				} else if (data.bookingBean.freight == '2') {
					$scope.frightTerms = "Prepaid";
				} else if (data.bookingBean.freight == '3') {
					$scope.frightTerms = "Third Party Collect";
				} else {
					$scope.frightTerms = "";
				}*/
/*
				if (data.bookingBean.otCharge == '1') {
					$scope.otherCharge = "Collect";
				} else if (data.bookingBean.otCharge == '2') {
					$scope.otherCharge = "Prepaid";
				} else if (data.bookingBean.otCharge == '3') {
					$scope.otherCharge = "Third Party Collect";
				} else {
					$scope.otherCharge = "";
				}*/
				/*if (data.bookingBean.bookingType == '1') {
					$scope.bookingType = "Collect";
				} else if (data.bookingBean.bookingType == '2') {
					$scope.bookingType = "Prepaid";
				} else if (data.bookingBean.bookingType == '3') {
					$scope.bookingType = "Third Party Collect";
				} else {
					$scope.bookingType = "";
				}*/
//till here
				if (data.bookingBean.gateoutStatus == "Completed") {
					$scope.value = true;
				} else if (data.bookingBean.gateoutStatus == "Pending") {
					$scope.value = false;
				}

				if ($scope.isEdit == true) {
					var val = $scope.bookingData.emptyRepo;
					var List = [{
						id: val,
						text: val
					}]
					$scope.repoList.push(List[0]);

				}



						    

				///POT4

				if (data.bookingBean.pod3 == null) {
					$scope.bookingData.pod3 = '';
				}


			});
		};

		$scope.$watch('bookingData.vessel', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '' && $scope.bookViaQt == false) {


				$http.post($stateParams.tenantid + '/app/commonUtility/getVoyageListByVessel', newValue).success(function(data) {
					$scope.voyageList = data;
				});
			}
			if (newValue != null && newValue != undefined && newValue != '' && $scope.bookViaQt == true) {
				$http.post($stateParams.tenantid + '/app/booking/getVoyListByVsl?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod + '&ves=' + newValue).success(function(data) {
					$scope.voyageList = data.voyList;
				})
			}
		});


		$scope.$watch('bookingData.connectvessel', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.post($stateParams.tenantid + '/app/commonUtility/getVoyageListByVessel', newValue).success(function(data) {
					$scope.voyageListConnect = data;
				});
			}

		});


		$http.post($stateParams.tenantid + '/app/booking/getUAEPort').success(function(data) {
			;

			$scope.UAEport = data.portList;

		});




		//empty Inventry





		$scope.$watchCollection('[bookingData.vessel,bookingData.voyage,bookingData.pol]', function(newValue, oldValue) {
			if ($scope.bookingData.vessel != null && $scope.bookingData.vessel != '' && $scope.bookingData.vessel != undefined
				&& $scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined) {
				if ($scope.isEdit != true) {
					$http.post($stateParams.tenantid + '/app/booking/CheckETADate?vessel=' + $scope.bookingData.vessel + '&voyage=' + $scope.bookingData.voyage + '&pol=' + $scope.bookingData.pol).success(function(data) {
						if (data.checkvalue == true) {
							$scope.check = false;
						} else {
							$scope.check = true;
							logger.logError('ETA Date should be greater than Booking Date !!');
						}

					});
				}
			}
		});



		

		$http.post($stateParams.tenantid + '/app/booking/getContainerType').success(function(data) {

			$scope.conTypeList = data;


		});

		$http.post($stateParams.tenantid + '/app/booking/getChargeType').success(function(data) {

			$scope.chargeTypeList = data;


		});

		$scope.$watch('bookingData.freight', function(newValue, oldValue) {
			if ($scope.bookingData.freight != '' &&
				$scope.bookingData.freight != undefined &&
				$scope.bookingData.freight != null) {

				if ($scope.bookingData.freight == 2) {
					for (var k = 0; k < $scope.bookingData.quotationDtl.length; k++) {
						$scope.bookingData.quotationDtl[k].payAt = $scope.bookingData.pol;
					}

				}
				else {
					for (var k = 0; k < $scope.bookingData.quotationDtl.length; k++) {
						$scope.bookingData.quotationDtl[k].payAt = $scope.bookingData.destination;
					}
				}

			}

		})
		$scope.quotationdetailtab = true;
		$scope.$watch('bookingData.quotation', function(newValue, oldValue) {
			// if($scope.isEdit != true){
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit != true) {


					$http.post($stateParams.tenantid + '/app/booking/getQuoteValid', newValue).success(function(dat) {
						$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);

						var requestDtAry = $scope.bookingData.quotationDate.split('/');
						var oldDateAry = $scope.bookingData.etdsailDate.split('/');

						var requestDtObj = new Date(
							requestDtAry[2],
							requestDtAry[1] - 1,
							requestDtAry[0]);
						var oldDateObj = new Date(
							oldDateAry[2].substring(0, 4),
							oldDateAry[1] - 1,
							oldDateAry[0]);



						if (requestDtObj >= oldDateObj) {

							$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
							$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
							$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
							$scope.bookingData.freight = angular.copy(dat.quoteBean.freight);
							$scope.bookingData.otCharge = angular.copy(dat.quoteBean.otCharge);
							$scope.bookingData.soc = angular.copy(dat.quoteBean.soc);
							$scope.bookingData.detentionTariffType = angular.copy(dat.quoteBean.detentionTariffType); 
							$scope.bookingData.haulageType = angular.copy(dat.quoteBean.haulageType);
							
							if (dat.quoteBean.origin != null && dat.quoteBean.origin != undefined && dat.quoteBean.origin != '') {
								$scope.bookingData.origin = angular.copy(dat.quoteBean.origin);
							}
							if ($scope.isEdit == false && dat.boxList != null && dat.boxList != undefined && dat.boxList != '' && dat.boxList.length > 0) {
								$scope.bookingData.boxData = angular.copy(dat.boxList);
							}
							console.log('$scope.bookingData.boxData', $scope.bookingData.boxData)
							//$scope.check = false;
							$scope.checkvalid = false;


							var len = $scope.bookingData.boxData.length;
							for (var i = 0; i < len; i++) {
								/*if ($scope.bookingData.boxData[i].cntrType == 'D20') {

									var newBoxData = {
										//bookingDtlId : '',
										cntrType: '20TK',
										noOfBox: $scope.bookingData.boxData[i].noOfBox,
										commodity: $scope.bookingData.boxData[i].commodity,
										hazardous: false,
										isOog: false,
										isSoc: false,
										temp: $scope.bookingData.boxData[i].temp,
										vent: $scope.bookingData.boxData[i].vent,
										humidity: $scope.bookingData.boxData[i].humidity,
										polfreeDays: $scope.bookingData.boxData[i].polfreeDays,
										freeDays: $scope.bookingData.boxData[i].freeDays,
										unCode: $scope.bookingData.boxData[i].unCode,
										imcoCode: $scope.bookingData.boxData[i].imcoCode,
									}
									$scope.bookingData.boxData.push(newBoxData);

									console.log('$scope.bookingData.boxData', $scope.bookingData.boxData)

								}*/

								//Anbu change

								//										if($scope.bookingData.boxData[i].commodity == '4'){
								//
								//											var newBoxData = {
								//											//bookingDtlId : '',
								//											//cntrType : '20TK',
								//											noOfBox : $scope.bookingData.boxData[i].noOfBox,
								//											commodity : $scope.bookingData.boxData[i].commodity,
								//											hazardous : true,
								//											isOog : false,
								//											isSoc :false,
								//											temp : $scope.bookingData.boxData[i].temp,
								//											vent : $scope.bookingData.boxData[i].vent,
								//											humidity: $scope.bookingData.boxData[i].humidity,
								//											polfreeDays : $scope.bookingData.boxData[i].polfreeDays,
								//											freeDays: $scope.bookingData.boxData[i].freeDays,
								//											unCode : $scope.bookingData.boxData[i].unCode,
								//											imcoCode : $scope.bookingData.boxData[i].imcoCode,
								//											}
								//											$scope.bookingData.boxData.push(newBoxData);
								//
								//											}
								//										
								//										if($scope.bookingData.boxData[i].cntrType == 'R40H' && $scope.bookingData.boxData[i].commodity == '6'){
								//
								//											var newBoxData = {
								//											//bookingDtlId : '',
								//											//cntrType : '20TK',
								//											noOfBox : $scope.bookingData.boxData[i].noOfBox,
								//											commodity : $scope.bookingData.boxData[i].commodity,
								//											hazardous : false,
								//											isOog : false,
								//											isSoc :false,
								//											temp : $scope.bookingData.boxData[i].temp,
								//											vent : $scope.bookingData.boxData[i].vent,
								//											humidity: $scope.bookingData.boxData[i].humidity,
								//											polfreeDays : $scope.bookingData.boxData[i].polfreeDays,
								//											freeDays: $scope.bookingData.boxData[i].freeDays,
								//											unCode : $scope.bookingData.boxData[i].unCode,
								//											imcoCode : $scope.bookingData.boxData[i].imcoCode,
								//											}
								//											$scope.bookingData.boxData.push(newBoxData);
								//
								//											}
								//										

								//
							}
							if ($scope.bookViaQt == true) {
								$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
								$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
								$scope.bookingData.destination = angular.copy(dat.quoteBean.pod);
								$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
								$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);

								$http.post($stateParams.tenantid + '/app/booking/getVesselList?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod).success(function(data) {
									$scope.vesselList = data.vesselList;
								})
							}

						} else {
							//$scope.check = true;
							$scope.checkvalid = true;
							$scope.bookingData.quotation = '';
							logger.logError('Please get the Rate revalidated from Pricing to match Sailing Date..');
						}



					});
				}
				if ($scope.isEdit == true) {

					if ($scope.prevquoteNo != $scope.bookingData.quotation) {

						$http.post($stateParams.tenantid + '/app/booking/getQuoteValidEdit?quote=' + $scope.bookingData.quotation + '&bookingNo=' + $scope.bookingData.bookingNo).success(function(dat) {

							$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);

							var requestDtAry = $scope.bookingData.quotationDate.split('/');
							var oldDateAry = $scope.bookingData.etdsailDate.split('/');

							var requestDtObj = new Date(
								requestDtAry[2],
								requestDtAry[1] - 1,
								requestDtAry[0]);
							var oldDateObj = new Date(
								oldDateAry[2].substring(0, 4),
								oldDateAry[1] - 1,
								oldDateAry[0]);

							if (requestDtObj >= oldDateObj) {

								$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);
								$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
								$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
								$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
								$scope.bookingData.freight = angular.copy(dat.quoteBean.freight);
								$scope.bookingData.otCharge = angular.copy(dat.quoteBean.otCharge);
								$scope.bookingData.soc = angular.copy(dat.quoteBean.soc);
								$scope.bookingData.detentionTariffType = angular.copy(dat.quoteBean.detentionTariffType);
								$scope.bookingData.haulageType = angular.copy(dat.quoteBean.haulageType);
								
								if (dat.quoteBean.origin != null && dat.quoteBean.origin != undefined && dat.quoteBean.origin != '') {
									$scope.bookingData.origin = angular.copy(dat.quoteBean.origin);
								}
								if ($scope.isEdit == true && dat.boxList != null && dat.boxList != undefined && dat.boxList != '' && dat.boxList.length > 0) {
									$scope.bookingData.boxData = angular.copy(dat.boxList);
								}




								if ($scope.bookViaQt == true) {
									$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
									$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
									$scope.bookingData.destination = angular.copy(dat.quoteBean.pod);
									$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
									$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);

									$http.post($stateParams.tenantid + '/app/booking/getVesselList?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod).success(function(data) {
										$scope.vesselList = data.vesselList;
									})
								}

							} else {
								//$scope.check = true;
								$scope.checkvalid = true;
								$scope.bookingData.quotation = '';
								logger.logError('Please get the Rate revalidated from Pricing to match Sailing Date..');
							}


						});
					}
					/*  else{
						  
						  $http.post($stateParams.tenantid+ '/app/booking/getQuoteValidEdit',newValue).success(function(dat) {
							  $scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);
								$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
								$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
								$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
								$scope.bookingData.freight= angular.copy(dat.quoteBean.freight);
								$scope.bookingData.otCharge= angular.copy(dat.quoteBean.otCharge);
								$scope.bookingData.soc=angular.copy(dat.quoteBean.soc);
								$scope.bookingData.detentionTariffType=angular.copy(dat.quoteBean.detentionTariffType);
									if(dat.quoteBean.origin!=null && dat.quoteBean.origin!=undefined && dat.quoteBean.origin!=''){
									$scope.bookingData.origin= angular.copy(dat.quoteBean.origin);										
								}
								if($scope.isEdit==true && dat.boxList!=null && dat.boxList!=undefined && dat.boxList!='' && dat.boxList.length>0){
									$scope.bookingData.boxData= angular.copy(dat.boxList);										
								}
							 
								if($scope.bookViaQt==true){
									$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
									$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
									$scope.bookingData.destination = angular.copy(dat.quoteBean.pod);
									$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
									$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);
									
									$http.post($stateParams.tenantid+ '/app/booking/getVesselList?pol='+$scope.bookingData.pol+'&pod='+$scope.bookingData.pod).success(function(data) {
										$scope.vesselList = data.vesselList;
									  })
								}					    	  
						  });
						  
					  }*/
				}






				$http.post($stateParams.tenantid + '/app/quotation/edit', newValue).success(function(datas) {
					$scope.bookingData.quotationDtl = datas.lQuotationBean;
					$scope.bookingData.totalList = datas.totalList;
					$scope.bookingData.quotationDate = datas.seaQuotationBean.validTill;
				}).error(function(datas) {

				});

			} else {
				$scope.bookingData.quotationDate = '';
				$scope.bookingData.freeDays = 0;
				$scope.bookingData.polfreeDays = 0;

			}

		});




		$scope.quotationEditChange = function(quotationNo) {

			if ($scope.isEdit == true) {
				$http.post($stateParams.tenantid + '/app/booking/getQuoteValidEdit?quote=' + $scope.bookingData.quotation + '&bookingNo=' + $scope.bookingData.bookingNo).success(function(dat) {
					$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);

					$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
					$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
					$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
					$scope.bookingData.freight = angular.copy(dat.quoteBean.freight);
					$scope.bookingData.otCharge = angular.copy(dat.quoteBean.otCharge);
					$scope.bookingData.soc = angular.copy(dat.quoteBean.soc);
					$scope.bookingData.detentionTariffType = angular.copy(dat.quoteBean.detentionTariffType);
					$scope.bookingData.haulageType = angular.copy(dat.quoteBean.haulageType);
					
					if (dat.quoteBean.origin != null && dat.quoteBean.origin != undefined && dat.quoteBean.origin != '') {
						$scope.bookingData.origin = angular.copy(dat.quoteBean.origin);
					}
					if ($scope.isEdit == true && dat.boxList != null && dat.boxList != undefined && dat.boxList != '' && dat.boxList.length > 0) {
						$scope.bookingData.boxData = angular.copy(dat.boxList);
					}



					if ($scope.bookViaQt == true) {
						$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
						$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
						$scope.bookingData.destination = angular.copy(dat.quoteBean.pod);
						$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
						$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);

						$http.post($stateParams.tenantid + '/app/booking/getVesselList?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod).success(function(data) {
							$scope.vesselList = data.vesselList;
						})
					}
				});
			}

		}



		$scope.$watch('bookingData.quotation', function(newValue, oldValue) {
			// if($scope.isEdit != true){
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit == true) {
					$http.post($stateParams.tenantid + '/app/booking/getQuoteValid', newValue).success(function(dat) {
						$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);
						$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
						$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
						$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
						$scope.bookingData.freight = angular.copy(dat.quoteBean.freight);
						$scope.bookingData.otCharge = angular.copy(dat.quoteBean.otCharge);
						$scope.bookingData.soc = angular.copy(dat.quoteBean.soc);
						$scope.bookingData.detentionTariffType = angular.copy(dat.quoteBean.detentionTariffType);
						$scope.bookingData.haulageType = angular.copy(dat.quoteBean.haulageType);
						
						if (dat.quoteBean.origin != null && dat.quoteBean.origin != undefined && dat.quoteBean.origin != '') {
							$scope.bookingData.origin = angular.copy(dat.quoteBean.origin);
						}
						if ($scope.isEdit == false && dat.boxList != null && dat.boxList != undefined && dat.boxList != '' && dat.boxList.length > 0) {
							$scope.bookingData.boxData = angular.copy(dat.boxList);
						}

						//Anbu

						var len = $scope.bookingData.boxData.length;
						for (var i = 0; i < len; i++) {



							//										if($scope.bookingData.boxData[i].commodity == '4'){
							//
							//											var newBoxData = {
							//											//bookingDtlId : '',
							//											//cntrType : '20TK',
							//											noOfBox : $scope.bookingData.boxData[i].noOfBox,
							//											commodity : $scope.bookingData.boxData[i].commodity,
							//											hazardous : true,
							//											isOog : false,
							//											isSoc :false,
							//											temp : $scope.bookingData.boxData[i].temp,
							//											vent : $scope.bookingData.boxData[i].vent,
							//											humidity: $scope.bookingData.boxData[i].humidity,
							//											polfreeDays : $scope.bookingData.boxData[i].polfreeDays,
							//											freeDays: $scope.bookingData.boxData[i].freeDays,
							//											unCode : $scope.bookingData.boxData[i].unCode,
							//											imcoCode : $scope.bookingData.boxData[i].imcoCode,
							//											}
							//											$scope.bookingData.boxData.push(newBoxData);
							//
							//											}
							//										
							//										if($scope.bookingData.boxData[i].cntrType == 'R40H' && $scope.bookingData.boxData[i].commodity == '6'){
							//
							//											var newBoxData = {
							//											//bookingDtlId : '',
							//											//cntrType : '20TK',
							//											noOfBox : $scope.bookingData.boxData[i].noOfBox,
							//											commodity : $scope.bookingData.boxData[i].commodity,
							//											hazardous : false,
							//											isOog : false,
							//											isSoc :false,
							//											temp : $scope.bookingData.boxData[i].temp,
							//											vent : $scope.bookingData.boxData[i].vent,
							//											humidity: $scope.bookingData.boxData[i].humidity,
							//											polfreeDays : $scope.bookingData.boxData[i].polfreeDays,
							//											freeDays: $scope.bookingData.boxData[i].freeDays,
							//											unCode : $scope.bookingData.boxData[i].unCode,
							//											imcoCode : $scope.bookingData.boxData[i].imcoCode,
							//											}
							//											$scope.bookingData.boxData.push(newBoxData);
							//
							//											}
							//										

							//
						}
						//



						if ($scope.bookViaQt == true) {
							$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
							$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
							$scope.bookingData.destination = angular.copy(dat.quoteBean.pod);
							$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
							$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);

							$http.post($stateParams.tenantid + '/app/booking/getVesselList?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod).success(function(data) {
								$scope.vesselList = data.vesselList;
							})
						}
					});
				}
				$http.post($stateParams.tenantid + '/app/quotation/edit', newValue).success(function(datas) {
					$scope.bookingData.quotationDtl = datas.lQuotationBean;
					$scope.bookingData.totalList = datas.totalList;
					$scope.bookingData.quotationDate = datas.seaQuotationBean.validTill;
				}).error(function(datas) {

				});

			} else {
				$scope.bookingData.quotationDate = '';
				$scope.bookingData.freeDays = 0;
				$scope.bookingData.polfreeDays = 0;

			}

		});





		$scope.approveBooking = function(bookingForm) {
			var rbDraft = {
				bookingBean: $scope.bookingData
			}
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {
				$http.post($stateParams.tenantid + '/app/booking/approve', rbDraft).success(function(result) {
					if (result.success) {
						logger.logSuccess("Approved Successfully!");
						// logger.logSuccess(result.message);


						$scope.cancel();
					} else {
						logger.logError(result.message);
					}
				});

			}
		};


		$scope.$watchCollection('[bookingData.voyage,bookingData.orgin,bookingData.pol,bookingData.customer,bookingData.pod,bookingData.pod1,bookingData.pod2,bookingData.fpod,bookingData.pod3,bookingData.destination,bookingData.bookingType]', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.orgin != null && $scope.bookingData.orgin != '' && $scope.bookingData.orgin != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.customer != null && $scope.bookingData.customer != '' && $scope.bookingData.customer != undefined
				&& $scope.bookingData.destination != null && $scope.bookingData.destination != '' && $scope.bookingData.destination != undefined
				&& $scope.bookingData.bookingType != null && $scope.bookingData.bookingType != '' && $scope.bookingData.bookingType != undefined

			) {
				
					$http.post($stateParams.tenantid + '/app/booking/rrrEditfromNewPage?orgin=' + $scope.bookingData.orgin + '&pol=' + $scope.bookingData.pol + '&mlo=' + $scope.bookingData.customer + '&pod=' + $scope.bookingData.pod + '&pod1=' + $scope.bookingData.pod1 + '&pod2=' + $scope.bookingData.pod2 + '&pod3=' + $scope.bookingData.pod3 + '&fpod=' + $scope.bookingData.fpod + '&destination=' + $scope.bookingData.destination + '&bookingNo=' + $scope.bookingData.bookingNo + '&voyage=' + $scope.bookingData.voyage + '&bookingType=' + $scope.bookingData.bookingType).success(function(data) {
						if (data != null && data != undefined && data.quoteList != null && data.quoteList != undefined && data.quoteList.length > 0) {
							$scope.quotationList = data.quoteList;
						} else {
							$scope.quotationList = [];
							logger.logError("No quote available!");
						}

					});
				
			} else {
				$scope.quotationList = [];
			}
		});

		$scope.$watch('bookingData.customer', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit != true)
					$scope.bookingData.shipper = newValue
			}
		});

		$scope.$watch('bookingData.fpod', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit != true) {
					$scope.bookingData.destination = newValue

				}
			} else {
				$scope.bookingData.destination = '';
			}
		});

		var bookingNo = $location.search().bookingNo;
		var quotationNoCR = $location.search().quotationNoCR;
		if (bookingNo == null || bookingNo == undefined) {
			$scope.isEdit = false;
			//						$scope.getOnloadList();
		} else {
			$scope.isEdit = true;
			$scope.editBooking(bookingNo);
		}

		if (quotationNoCR != null && quotationNoCR != undefined && quotationNoCR != '') {
			$scope.bookingData.quotation = angular.copy(quotationNoCR);
			$scope.bookViaQt = true;
		}

		/*$http.get($stateParams.tenantid+ '/app/commonUtility/getPort').success(function(data) {
			$scope.rPodList = data.commonUtilityBean;
		});*/

		$scope.reset = function() {
			$scope.deleteIds = [];
			if ($scope.isEdit == true) {
				$scope.editBooking(bookingNo);
			} else if ($scope.bookViaQt == true) {

				$scope.bookingData = {
					bookingId: '',
					bookingNo: '',
					bookingDate: today,
					origin: '',
					vessel: '',
					voyage: '',
					pol: '',
					customer: '',
					invtocustomer: '',
					invtocustomerName: '',
					customerName: '',
					pod: '',
					quotation: '',
					destination: '',
					service: 'COC',
					payer: '',
					line: '',
					agent: '',
					quotationDate: '',
					agentParty: '',
					shipper: '',
					consignee: '',
					fforwarder: '',
					notifyParty: '',
					leg: '',
					pod1: '',
					facParty: '',
					irbParty: '',
					cha: '',
					stuffing: '',
					rLicd: '',
					rPol: '',
					rPod: '',
					rDicd: '',
					rSwitchAgent: '',
					rSwitchPort: '',
					carriageBy: '',
					freeDays: 0,
					remarks: '',
					otCharge: '',
					freight: '',
					haulageType:'',
					//									tsData : [],
					boxData: [],
					addchargeData: [],
					//									jobData : [],
					//									chrgData : [],
					//									cntrData : []
					routingData: [],
					hsCode: ''


				};

				$scope.bookingData.quotation = angular.copy(quotationNoCR);
			} else {
				$scope.bookingData = {
					bookingId: '',
					bookingNo: '',
					bookingDate: today,
					origin: '',
					vessel: '',
					voyage: '',
					pol: '',
					customer: '',
					invtocustomer: '',
					invtocustomerName: '',
					customerName: '',
					pod: '',
					quotation: '',
					destination: '',
					service: 'COC',
					payer: '',
					line: '',
					leg: '',
					pod1: '',
					agent: '',
					quotationDate: '',
					agentParty: '',
					shipper: '',
					consignee: '',
					fforwarder: '',
					notifyParty: '',
					facParty: '',
					irbParty: '',
					cha: '',
					stuffing: '',
					rLicd: '',
					rPol: '',
					rPod: '',
					rDicd: '',
					rSwitchAgent: '',
					rSwitchPort: '',
					carriageBy: '',
					freeDays: 0,
					polfreeDays: 0,
					remarks: '',
					otCharge: '',
					freight: '',
					soc: '',
					haulageType:'',
					boxData: [],
					addchargeData: [],
					routingData: [],
					hsCode: ''


				};
			}
		}

		//					$scope.addTsRow = function(){
		//						$scope.bookingData.tsData.push( $scope.tempTsData);
		//					}

		$scope.addBxRow = function() {
			var tempBoxData = {
				bookingDtlId: '',
				cntrType: '',
				noOfBox: '',
				commodity: '',
				hazardous: false,
				isOog: false,
				isSoc: false,
				temp: '',
				vent: '',
				humidity: '',
			}
			$scope.bookingData.boxData.push(tempBoxData);
		}

		$scope.addBxRow();

		$scope.addRtRow = function() {
			var tempRtData = {
				bookingRoutingId: '',
				fromPort: '',
				toPort: '',
				throughSlot: '',
				vessel: '',
				voyage: '',
				eta: '',
				etd: '',
				status: '',
				rVesselList: $scope.vesselList,
				rVoyageList: []
			}
			$scope.bookingData.routingData.push(tempRtData);
		}

		//					$scope.addCredRowJB = function(){
		//						$scope.bookingData.jobData.push( $scope.tempJobData);
		//					}
		//					
		//					$scope.addCredRowCh = function(){
		//						$scope.bookingData.chrgData.push( $scope.tempChrgData);
		//					}

		$scope.addCredRowCD = function() {
			var tempCntrData = {
				bookingCntrId: '',
				cntrType: '',
				cntrNo: '',
				sealNo: '',
				dropOffMode: '',
				isDG: false,
				isReefer: false,
				isFlexi: false,
				isOOG: false,
				isSoc: false
			}
			$scope.bookingData.cntrData.push(tempCntrData);
		}

		//////////////Delete ROW////////////////////////////


		$scope.removeBxRow = function() {
			var count = 0;
			ngDialog.openConfirm().then(function() {
				//if ($scope.isEdit == false) {
					var tmpDelList = [];

					for (var i = $scope.bookingData.boxData.length - 1; i >= 0; i--) {
						if ($scope.bookingData.boxData[i].select == true) {
							count++;
							tmpDelList.push($scope.bookingData.boxData[i]);
							$scope.bookingData.boxData.splice(i, 1);
						}
					}
					if (count > 0) {
						logger.logSuccess('Deleted Successfully');
					} else {
						logger.logError('Please select the row to delete!');
					}
				/*} else if ($scope.isEdit == true) {
					var delCheck = false;
					var tmpDelList = [];
					for (var i = $scope.bookingData.boxData.length - 1; i >= 0; i--) {
						if ($scope.bookingData.boxData[i].select == true) {
							count++;
							tmpDelList.push($scope.bookingData.boxData[i]);
							 $scope.bookingData.boxData.splice(i, 1);
						}
					}
					for (var i = 0; i < tmpDelList.length; i++) {
						if (tmpDelList[i].bookingDtlId != null && tmpDelList[i].bookingDtlId > 0) {
							$http.post($stateParams.tenantid + '/app/booking/deleteDtl', tmpDelList[i].bookingDtlId).success(function(data) {
								if (data.success) {
									//						        		logger.logSuccess('Deleted Successfully');
									delCheck = true;
								} else {
									logger.logError('Unable to delete');
								}
							})
						}
					}
					if (delCheck == true) {
						for (var i = $scope.bookingData.boxData.length - 1; i >= 0; i--) {
							if ($scope.bookingData.boxData[i].select == true) {
								count++;
								$scope.bookingData.boxData.splice(i, 1);
							}
						}
					}
					if (count > 0 && delCheck == true) {
						logger.logSuccess('Deleted Successfully');
					} else if (count == 0) {
						logger.logError('Please select the row to delete!');
					}
				}*/
			})
		}


		$scope.removeRtRow = function() {

			ngDialog.openConfirm().then(function() {
				if ($scope.isEdit == false) {
					var tmpDelList = [];
					for (var i = $scope.bookingData.routingData.length - 1; i >= 0; i--) {
						if ($scope.bookingData.routingData[i].selectRt == true) {
							tmpDelList.push($scope.bookingData.routingData[i]);
							$scope.bookingData.routingData.splice(i, 1);
						}
					}
					logger.logSuccess('Deleted Successfully');
				} else if ($scope.isEdit == true) {
					var tmpDelList = [];
					for (var i = $scope.bookingData.routingData.length - 1; i >= 0; i--) {
						if ($scope.bookingData.routingData[i].selectRt == true) {
							tmpDelList.push($scope.bookingData.routingData[i]);
							$scope.bookingData.routingData.splice(i, 1);
						}
					}
					for (var i = 0; i < tmpDelList.length; i++) {
						if (tmpDelList[i].bookingRoutingId != null && tmpDelList[i].bookingRoutingId > 0) {
							$http.post($stateParams.tenantid + '/app/booking/deleteBkRouting', tmpDelList[i].bookingRoutingId).success(function(data) {
								if (data.success) {
									logger.logSuccess('Deleted Successfully');
								} else {
									logger.logError('Unable to delete');
								}
							})
						}
					}
				}
			})
		}
		///////////Delete ROW end//////////////////////////////////////



		$scope.checkdplicatesruchargedestFlag = function() {
			var farentheat = true;
			if ($scope.bookingData.boxData != null) {
				var len = $scope.bookingData.boxData.length;
				for (var i = 0; i < len; i++) {
					if ($scope.bookingData.boxData[i].cntrType == 'R40H' && $scope.bookingData.boxData[i].commodity == '6') {
						if ($scope.bookingData.boxData[i].temp != undefined &&
							$scope.bookingData.boxData[i].temp != null
							&& $scope.bookingData.boxData[i].temp != '') {
							if ($scope.bookingData.boxData[i].vent != undefined
								&& $scope.bookingData.boxData[i].vent != null
								&& $scope.bookingData.boxData[i].vent != '') {
								if ($scope.bookingData.boxData[i].humidity != undefined
									&& $scope.bookingData.boxData[i].humidity != null
									&& $scope.bookingData.boxData[i].humidity != '') {

								}
								else {
									farentheat = false;
									logger.logError('Please Select Humidity');

								}
							} else {
								farentheat = false;
								logger.logError('Please Select Vent');
							}
						} else {
							farentheat = false;
							logger.logError('Please Select Temperature(°C)');
						}
					}
				}




			}
			return farentheat;

		}

		//CHECK HAZ ---------------------------------

		$scope.checkdplicatesruchargedestFlaghaz = function() {
			var farentheathaz = true;
			if ($scope.bookingData.boxData != null) {
				var len = $scope.bookingData.boxData.length;
				for (var i = 0; i < len; i++) {
					if ($scope.bookingData.boxData[i].commodity == '4') {
						if ($scope.bookingData.boxData[i].hazardous != undefined &&
							$scope.bookingData.boxData[i].hazardous != null
							&& $scope.bookingData.boxData[i].hazardous != '') {
							if ($scope.bookingData.boxData[i].unCode != undefined
								&& $scope.bookingData.boxData[i].unCode != null
								&& $scope.bookingData.boxData[i].unCode != '') {
								if ($scope.bookingData.boxData[i].imcoCode != undefined
									&& $scope.bookingData.boxData[i].imcoCode != null
									&& $scope.bookingData.boxData[i].imcoCode != '') {

								}
								else {
									farentheathaz = false;
									logger.logError('Please Select IMCO Class');

								}
							} else {
								farentheathaz = false;
								logger.logError('Please Select UN Code');
							}
						} else {
							farentheathaz = false;
							logger.logError('Please Select Hazardous Cargo');
						}
					}
				}




			}
			return farentheathaz;

		}

		//CHECK HAZ END-----------------------------

		$scope.checkdplicatesruchargedestFlagReefer = function() {
			var farentheat = true;
			if ($scope.bookingData.boxData != null) {
				var len = $scope.bookingData.boxData.length;
				for (var i = 0; i < len; i++) {
					if ($scope.bookingData.boxData[i].commodity == '8' || $scope.bookingData.boxData[i].commodity == '6') {
						if (($scope.bookingData.boxData[i].cntrType == 'R40H' && $scope.bookingData.boxData[i].commodity == '8') || ($scope.bookingData.boxData[i].cntrType == 'R40H' && $scope.bookingData.boxData[i].commodity == '6')) {
						}
						else {
							farentheat = false;
							logger.logError('Container Type Should be R40H');
						}

					}
				}




			}
			return farentheat;

		}

		//					 var destFlag = $scope.checkdplicatesruchargedestFlag();
		//
		//					 if(destFlag)
		$scope.saveFinal = function() {
			if ($scope.saveCount == 0) {

				var rb = {
					bookingBean: $scope.bookingData
				}

				var destFlag = $scope.checkdplicatesruchargedestFlag();
				var reeferFlag = $scope.checkdplicatesruchargedestFlagReefer();
				var hazFlag = $scope.checkdplicatesruchargedestFlaghaz();

				if (destFlag) {
					if (reeferFlag) {
						if (hazFlag) {

							var potcondd = $scope.limtTerminals_CondFinalSave(rb);



							/*if(rb.bookingBean.pod == null || rb.bookingBean.pod =="" || rb.bookingBean.pod == undefined){
								rb.bookingBean.pod  = rb.bookingBean.fpod;
							}
							
								
							
								$http .post( $stateParams.tenantid + '/app/booking/save', rb) .success(	function(data) {
									if (data.success == true) {
										$scope.saveCount++;
										logger .logSuccess('Booking Saved Successfully!!!')
										$scope.cancelsave();
										$scope.cancel();
									} else {
										if (data.message != null && data.message != '') {
											logger.logError(data.message)
										} else {
											logger.logError("Cannot be saved. Please try again");
											$scope.check = false;
										}
									}
								});	*/
						}
					}
				}
			} else {
				logger.logError("Already saved!");
				$scope.check = false;
			}
		}


		//// Final Save conditon

		$scope.limtTerminals_CondFinalSave = function(rb) {
			var potcond1 = false;

			if ($scope.bookingData.bookingType == '2' || $scope.bookingData.bookingType == '3' || $scope.bookingData.bookingType == '4' || $scope.bookingData.bookingType == '5' || $scope.bookingData.bookingType == '8' || $scope.bookingData.bookingType == '9') {

				if ($scope.bookingData.pod.substring(0, 5) == 'AEJEA' || $scope.bookingData.pod1.substring(0, 5) == 'AEJEA' || $scope.bookingData.pod2.substring(0, 5) == 'AEJEA') {

					$http.post($stateParams.tenantid + '/app/booking/checkTerminalsCondforPOTS', $scope.bookingData).success(function(data) {
						if (data.potCheckFlag == 'SUCCESS') {
							potcond1 = true;

						} else if (data.potCheckFlag == 'STOP') {
							potcond1 = false;
							$scope.alertmessage = data.potCheckMsg;
							ngDialog.openConfirm({
								template: 'sugestAlert1ForFinalSavePOTs',
								scope: $scope
							}).then(function(value) {

							})
						} else if (data.potCheckFlag == 'SUGGEST') {
							potcond1 = false;
							$scope.alertmessage = data.potCheckMsg;

							ngDialog.openConfirm({
								template: 'sugestAlert2FoFinalSaverPOTs',
								scope: $scope
							}).then(function(value) {

							})
						}
						if (potcond1 == true) {
							$scope.finalSaveMode(rb);
						}
					});
				} else {
					$scope.finalSaveMode(rb);
				}
			} else {
				$scope.finalSaveMode(rb);
			}
		}


		$scope.finalSaveMode = function() {

			var rb = {
				bookingBean: $scope.bookingData
			}


			if (rb.bookingBean.pod == null || rb.bookingBean.pod == "" || rb.bookingBean.pod == undefined) {
				rb.bookingBean.pod = rb.bookingBean.fpod;
			}

			$http.post($stateParams.tenantid + '/app/booking/save', rb).success(function(data) {
				if (data.success == true) {
					$scope.saveCount++;
					logger.logSuccess('Booking Saved Successfully!!!')
					$scope.cancelsave();
					$scope.cancel();
				} else {
					if (data.message != null && data.message != '') {
						logger.logError(data.message);
						$scope.check = false;
					} else {
						logger.logError("Cannot be saved. Please try again");
						$scope.check = false;
					}
				}
			});
		}


		$scope.finalSaveMode = function() {

			var rb = {
				bookingBean: $scope.bookingData
			}
			var additionFlag = $scope.checkAdditionalCharges();
			if (additionFlag) {



				if (rb.bookingBean.pod == null || rb.bookingBean.pod == "" || rb.bookingBean.pod == undefined) {
					rb.bookingBean.pod = rb.bookingBean.fpod;
				}

				$http.post($stateParams.tenantid + '/app/booking/save', rb).success(function(data) {
					if (data.success == true) {
						$scope.saveCount++;
						logger.logSuccess('Booking Saved Successfully!!!')
						$scope.cancelsave();
						$scope.cancel();
					} else {
						if (data.message != null && data.message != '') {
							logger.logError(data.message);
							$scope.check = false;
						} else {
							logger.logError("Cannot be saved. Please try again");
							$scope.check = false;
						}
					}
				});
			}
		}





		$scope.finalSaveMode = function() {

			var rb = {
				bookingBean: $scope.bookingData
			}

			var additionFlag = $scope.checkAdditionalCharges();
			if (additionFlag) {


				if (rb.bookingBean.pod == null || rb.bookingBean.pod == "" || rb.bookingBean.pod == undefined) {
					rb.bookingBean.pod = rb.bookingBean.fpod;
				}

				$http.post($stateParams.tenantid + '/app/booking/save', rb).success(function(data) {
					if (data.success == true) {
						$scope.saveCount++;
						logger.logSuccess('Booking Saved Successfully!!!')
						$scope.cancelsave();
						$scope.cancel();
					} else {
						if (data.message != null && data.message != '') {
							logger.logError(data.message);
							$scope.check = false;
						} else {
							logger.logError("Cannot be saved. Please try again");
							$scope.check = false;
						}
					}
				});
			}
		}







		//////// draft //////////////////////////////////

		$scope.saveFinalDraft = function() {
			if ($scope.saveCount == 0) {

				var rb = {
					bookingBean: $scope.bookingData
				}

				var destFlag = $scope.checkdplicatesruchargedestFlag();
				var reeferFlag = $scope.checkdplicatesruchargedestFlagReefer();
				//var hazFlag = $scope.checkdplicatesruchargedestFlaghaz();


				if (destFlag) {
					if (reeferFlag) {
						//if (hazFlag) {

							var potcondd = $scope.limtTerminals_Cond(rb);
							/*	 if(potcondd == true){
	
	
								if(rb.bookingBean.pod == null || rb.bookingBean.pod =="" || rb.bookingBean.pod == undefined){
									rb.bookingBean.pod  = rb.bookingBean.fpod;
								}
								
									
								
									$http .post( $stateParams.tenantid + '/app/booking/saveDraft', rb) .success(	function(data) {
										if (data.success == true) {
											$scope.saveCount++;
											logger .logSuccess('Booking Saved Successfully!!!')
											$scope.cancelsave();
											$scope.cancel();
										} else {
											if (data.message != null && data.message != '') {
												logger.logError(data.message)
											} else {
												logger.logError("Cannot be saved. Please try again");
												$scope.check = false;
											}
										}
									});	
								 }*/
						//}
					}
				}
			} else {
				logger.logError("Already saved!");
				$scope.check = false;
			}
		}

		$scope.cancelsave = function() {
			ngDialog.close();


		}

		$scope.savewithoutHS = function() {
			ngDialog.close();


		}


		/// draft condition

		$scope.limtTerminals_Cond = function(rb) {
			var potcond1 = false;

			if ($scope.bookingData.bookingType == '2' || $scope.bookingData.bookingType == '3' || $scope.bookingData.bookingType == '4' || $scope.bookingData.bookingType == '5' || $scope.bookingData.bookingType == '8' || $scope.bookingData.bookingType == '9')  {

				if ($scope.bookingData.pod.substring(0, 5) == 'AEJEA' || $scope.bookingData.pod1.substring(0, 5) == 'AEJEA' || $scope.bookingData.pod2.substring(0, 5) == 'AEJEA') {

					$http.post($stateParams.tenantid + '/app/booking/checkTerminalsCondforPOTS', $scope.bookingData).success(function(data) {
						if (data.potCheckFlag == 'SUCCESS') {
							potcond1 = true;

						} else if (data.potCheckFlag == 'STOP') {
							potcond1 = false;
							$scope.alertmessage = data.potCheckMsg;
							ngDialog.openConfirm({
								template: 'sugestAlert1ForPOTs',
								scope: $scope
							}).then(function(value) {

							})
						} else if (data.potCheckFlag == 'SUGGEST') {
							potcond1 = false;
							$scope.alertmessage = data.potCheckMsg;

							ngDialog.openConfirm({
								template: 'sugestAlert2ForPOTs',
								scope: $scope
							}).then(function(value) {

							})
						}
						if (potcond1 == true) {
							$scope.fffinalDraft(rb);
						}
					});
				} else {
					$scope.fffinalDraft(rb);
				}
			} else {
				$scope.fffinalDraft(rb);
			}
		}


		/// draft save
		$scope.fffinalDraft = function() {

			var rb = {
				bookingBean: $scope.bookingData
			}

			if (rb.bookingBean.pod == null || rb.bookingBean.pod == "" || rb.bookingBean.pod == undefined) {
				rb.bookingBean.pod = rb.bookingBean.fpod;
			}

			$http.post($stateParams.tenantid + '/app/booking/saveDraft', rb).success(function(data) {
				if (data.success == true) {
					$scope.saveCount++;
					logger.logSuccess('Booking Saved Successfully!!!')
					$scope.cancelsave();
					$scope.cancel();
				} else {
					if (data.message != null && data.message != '') {
						logger.logError(data.message);
						$scope.check = false;
					} else {
						logger.logError("Cannot be saved. Please try again");
						$scope.check = false;
					}
				}
			});
		}




		$scope.checkAdditionalCharges = function() {
			var surchargeQua = true;
			if ($scope.bookingData.addchargeData != null) {
				var len = $scope.bookingData.addchargeData.length;
				for (var i = 0; i < len; i++) {
					if ($scope.bookingData.addchargeData[i].addchrgcurrency != undefined &&
						$scope.bookingData.addchargeData[i].addchrgcurrency != null
						&& $scope.bookingData.addchargeData[i].addchrgcurrency != '') {
						if ($scope.bookingData.addchargeData[i].bookingqty != undefined
							&& $scope.bookingData.addchargeData[i].bookingqty != null
							&& $scope.bookingData.addchargeData[i].bookingqty != ''
							&& $scope.bookingData.addchargeData[i].bookingqty >= 1) {

						}
						else {
							surchargeQua = false;
							logger.logError('Please Change the Invalid Quantity......!!!');
						}

						if ($scope.bookingData.addchargeData[i].bookingrate != undefined
							&& $scope.bookingData.addchargeData[i].bookingrate != null
							&& $scope.bookingData.addchargeData[i].bookingrate != '') {

						}
						else {
							surchargeQua = false;
							logger.logError('Please Select Rate');
						}
						/*  }
						  else{
							   surchargeQua = false;
						   logger.logError('Please Select Quantity'); 
						   }*/

					} else {
						surchargeQua = false;
						logger.logError('Please Select Currency');
					}

				}




			}
			return surchargeQua;

		}



		$scope.updateFinal = function(rb) {
			$scope.check = true;

			var destFlag = $scope.checkdplicatesruchargedestFlag();
			var reeferFlag = $scope.checkdplicatesruchargedestFlagReefer();
			var hazFlag = $scope.checkdplicatesruchargedestFlaghaz();

			if (destFlag) {
				if (reeferFlag) {
					if (hazFlag) {

						var additionFlag = $scope.checkAdditionalCharges();
						if (additionFlag) {

							if (rb.bookingBean.quotation == undefined) {
								rb.bookingBean.quotation = "";
							} if (rb.bookingBean.quotation == null) {
								rb.bookingBean.quotation = "";
							}

							$http.post($stateParams.tenantid + '/app/booking/update', rb).success(function(data) {
								if (data.success == true) {
									logger.logSuccess(data.message)
									$scope.cancel();
								} else {
									if (data.message != null && data.message != '') {
										logger.logError(data.message)
										$scope.check = false;
									} else {
										logger.logError("Cannot be saved. Please try again");
										$scope.check = false;
									}
								}
							});
						}
					}
				}
			}
		}
		$scope.checkundefined = function(value) {
			var invalid = false;
			if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
				invalid = true;
			}
			return invalid;

		}

		$scope.changecolor = function(id) {
			$('#' + id + ' .selectivityId').find('input').css(
				"border-color", "red");
		}

		$scope.changecolor = function(id) {
			$('#' + id + ' .selectivityId').find('input').css(
				"border-color", "red");

		}
		$scope.clearcolor = function(id) {
			$('#' + id + ' .selectivityId').find('input').css(
				"border-color", "#e8dddd");

		}


		$scope.checkValidation = function() {

			var alertmsg = "<ui><h4 backgroundcolor=green>Please fill the required fields</h4>";
			var msg = "";

			if ($scope.checkundefined($scope.bookingData.quotation)) {
				msg = msg + "<li>Quotation :Field is required.</li>";
				$scope.changecolor('quotation');
			} else {
				$scope.clearcolor('quotation');
			}
			//if ($scope.bookingData.bookingType == '2' || $scope.bookingData.bookingType == '3' || $scope.bookingData.bookingType == '4' || $scope.bookingData.bookingType == '5') {
			if ($scope.bookingData.bookingType == '2' || $scope.bookingData.bookingType == '3' || $scope.bookingData.bookingType == '4' || $scope.bookingData.bookingType == '5' || $scope.bookingData.bookingType == '8' || $scope.bookingData.bookingType == '9') {
				if ($scope.checkundefined($scope.bookingData.pod)) {
					msg = msg + "<li>POT :Field is required.</li>";
					$scope.changecolor('bookingType');
				} else {
					$scope.clearcolor('bookingType');
				}
			}

			angular.forEach($scope.bookingData.boxData, function(chargesDetail, index) {
				//					        
				if ($scope.checkundefined(chargesDetail.commodity)) {
					msg = msg + "<li>Row :" + (index + 1) + "# Commodity :Field is required.</li>";
					$scope.changecolor('commodity' + index);
				} else {
					$scope.clearcolor('commodity' + index);
				}

			});
			alertmsg = alertmsg + msg + "</ui>";
			if ($scope.checkundefined(msg)) {
				return '';
			} else {
				return alertmsg;
			}

		}













		$scope.updateQuote = function(bookingForm) {
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {


				var rb = {
					bookingBean: $scope.bookingData
				}


				$http.post($stateParams.tenantid + '/app/booking/updateQuote', rb).success(function(result) {
					if (result.success) {
						logger.logSuccess("Update Successfully!");
						$state.go("app.documentation.booking.list", { tenantid: $stateParams.tenantid });
					} else {
						logger.logError(result.message);
					}
				});

			}

		};


		//Anbu

		$scope.updateBookingType = function(bookingForm) {
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {


				var rb = {
					bookingBean: $scope.bookingData
				}


				$http.post($stateParams.tenantid + '/app/booking/updateBookingType', rb).success(function(result) {
					if (result.success) {
						logger.logSuccess("Update Successfully!");
						$state.go("app.documentation.booking.list", { tenantid: $stateParams.tenantid });
					} else {
						logger.logError(result.message);
					}
				});

			}

		};



		$scope.updateTempFinal = function(bookingForm) {
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {


				var rb = {
					bookingBean: $scope.bookingData
				}


				$http.post($stateParams.tenantid + '/app/booking/updateTemp', rb).success(function(result) {
					if (result.success) {
						logger.logSuccess("Update Successfully!");
						$state.go("app.documentation.booking.list", { tenantid: $stateParams.tenantid });
					} else {
						logger.logError(result.message);
					}
				});

			}

		};



		$scope.updateBookAddCharge = function(bookingForm) {
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {


				var rb = {
					bookingBean: $scope.bookingData
				}


				$http.post($stateParams.tenantid + '/app/booking/updateBookAddCharge', rb).success(function(result) {
					if (result.success) {
						logger.logSuccess("Update Successfully!");
						$state.go("app.documentation.booking.list", { tenantid: $stateParams.tenantid });
					} else {
						logger.logError(result.message);
					}
				});

			}

		};






		$scope.updateTemp = function(bookingForm) {
			if ($scope.isEdit == false) {
				var msg = $scope.checkValidation();
			}
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {
				if (new validationService().checkFormValidity(bookingForm)) {

					if ($scope.bookingData.boxData != null && $scope.bookingData.boxData.length > 0) {
						var rb = {
							bookingBean: $scope.bookingData
						}

						$http.post($stateParams.tenantid + '/app/booking/CheckbookBlCount?bookingNo=' + rb.bookingBean.bookingNo).success(function(data) {
							if (data.checksi > 0) {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  The Temp,Vent and Humidity details will be updated to SI and BL.Are you sure you want to update?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									$scope.updateTempFinal(rb);
								})
							} else {
								$scope.updateTempFinal(rb);
							}

						});



					} else {
						logger.logError('Please provide container detail');
					}
				} else {
					toaster.pop('error',
						"Please fill the required fields",
						logger
							.getErrorHtmlNew($scope.bookingForm.$validationSummary),
						5000, 'trustedHtml');
				}
			}
		}








		$scope.saveBooking = function(bookingForm) {
			if ($scope.isEdit == false) {
				var msg = $scope.checkValidation();
			}
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {
				if (new validationService().checkFormValidity(bookingForm)) {

					if ($scope.bookingData.boxData != null && $scope.bookingData.boxData.length > 0) {
						var rb = {
							bookingBean: $scope.bookingData
						}

						var count = 0;


						var fpod = rb.bookingBean.fpod.substring(0, 5);

						/*if (fpod == 'AEJEA' || fpod == 'DJJIB' || fpod == 'BHBAH') {
							count = 1;
						}*/


						if ($scope.isEdit) {
							if ($scope.bookingData.quotation == '') {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									if (count > 0 && !rb.bookingBean.hsCode) {
										ngDialog.openConfirm({
											template:

												' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> No shipments will be accepted without HS Code. </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

												'    <button class="btn btn-info" type="button" ng-click="confirm()">Update</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
											plain: true,
											scope: $scope
										}).then(function(value) {

											$scope.updateFinal(rb);
										})
									}
									else {
										$scope.updateFinal(rb);
									}


								})
							} else {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.updateFinal(rb);
									})
								}
								else {
									$scope.updateFinal(rb);
								}
							}
						} else {
							if ($scope.bookingData.quotation == '') {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									if (count > 0 && !rb.bookingBean.hsCode) {
										ngDialog.openConfirm({
											template:

												' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

												'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
											plain: true,
											scope: $scope
										}).then(function(value) {

											$scope.saveFinal(rb);
										})
									}
									else {
										$scope.saveFinal(rb);
									}
								})
							} else if ($scope.bookingData.fpod.substring(0, 2) == 'YE') {

								{
									ngDialog.openConfirm({
										template: 'yemeniPortsTemplate',
										scope: $scope
									}).then(function(value) {

										$scope.saveFinal(rb);
									})
								}
							}

							else if ($scope.bookingData.etdsailDate) {


								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  Please confirm Vessel Timing has been updated.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									$scope.saveFinal(rb);
								})

							}
							else {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.saveFinal(rb);
									})
								}
								else {
									$scope.saveFinal(rb);
								}
							}

						}

					} else {
						logger.logError('Please provide container detail');
					}
				} else {
					toaster.pop('error',
						"Please fill the required fields",
						logger
							.getErrorHtmlNew($scope.bookingForm.$validationSummary),
						5000, 'trustedHtml');
				}
			}
		}
		$scope.from = $location.search().from;

		$scope.cancel = function() {
			if ($scope.from == 'conTrack') {
				$state.go('app.cim.containerBank.containerBankList');
			} else {
				$state.go('app.documentation.booking.list', {
					tenantid: $stateParams.tenantid
				});
			}

		}







		$scope.saveBookingDraft = function(bookingForm) {
			if ($scope.isEdit == false) {
				var msg = $scope.checkValidation();
			}
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {
				if (new validationService().checkFormValidity(bookingForm)) {

					if ($scope.bookingData.boxData != null && $scope.bookingData.boxData.length > 0) {
						var rb = {
							bookingBean: $scope.bookingData
						}

						var count = 0;


						var fpod = rb.bookingBean.fpod.substring(0, 5);
/*
						if (fpod == 'AEJEA' || fpod == 'DJJIB' || fpod == 'BHBAH') {
							count = 1;
						}*/


						if ($scope.isEdit) {
							if ($scope.bookingData.quotation == '') {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									if (count > 0 && !rb.bookingBean.hsCode) {
										ngDialog.openConfirm({
											template:

												' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> No shipments will be accepted without HS Code. </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

												'    <button class="btn btn-info" type="button" ng-click="confirm()">Update</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
											plain: true,
											scope: $scope
										}).then(function(value) {

											$scope.updateFinal(rb);
										})
									}
									else {
										$scope.updateFinal(rb);
									}


								})
							} else {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.updateFinal(rb);
									})
								}
								else {
									$scope.updateFinal(rb);
								}
							}
						} else {
							if ($scope.bookingData.quotation == '') {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									if (count > 0 && !rb.bookingBean.hsCode) {
										ngDialog.openConfirm({
											template:

												' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

												'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
											plain: true,
											scope: $scope
										}).then(function(value) {

											$scope.saveFinalDraft(rb);
										})
									}
									else {
										$scope.saveFinalDraft(rb);
									}
								})
							} else if ($scope.bookingData.fpod.substring(0, 2) == 'YE') {

								{
									ngDialog.openConfirm({
										template: 'yemeniPortsTemplate',
										scope: $scope
									}).then(function(value) {

										$scope.saveFinalDraft(rb);
									})
								}
							}

							else if ($scope.bookingData.etdsailDate) {


								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  Please confirm Vessel Timing has been updated.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									$scope.saveFinalDraft(rb);
								})

							}
							else {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.saveFinalDraft(rb);
									})
								}
								else {
									$scope.saveFinalDraft(rb);
								}
							}

						}

					} else {
						logger.logError('Please provide container detail');
					}
				} else {
					toaster.pop('error',
						"Please fill the required fields",
						logger
							.getErrorHtmlNew($scope.bookingForm.$validationSummary),
						5000, 'trustedHtml');
				}
			}
		}


		$scope.checkBookingCRO = function() {

			$scope.quotation = {
				service: '',
				aol: '',
				origin: '',
				customer: '',
				salesPerson: '',
				vendor: '',
				attention: '',
				quotationDate: '',
				branch: '',
				aod: '',
				destination: '',
				shipper: '',
				salesType: '',
				carrier: '',
				termConditions: '',
				mode: '1',
				currency: '',
				term: '',
				commodity: '',
				consignee: '',
				nominatedBy: '',
				validityDate: '',
				remarks: '',
				vessel: '',
				dimensionName: '',
				conNumber: '',
				containerreleaseCode: '',
				quotationDtl: [{ id: 0, conType: '', quantity: '', depot: '', allocDate: '' }],
				sealDtl: [{ id: 0, sealNo: '', sealFrom: '', sealTo: '', count: '' }]

			}









			var bookingNo = $location.search().bookingNo;
			$http.post($stateParams.tenantid + '/app/booking/getCRO', bookingNo).success(function(datas) {
				$scope.quotation = datas.seaQuotationBean;
				$scope.quotation.bookingNo = datas.seaQuotationBean.bookingNo;
				$scope.quotation.quotationDtl = datas.lQuotationBean;
				$scope.quotation.sealDtl = datas.sealdtl;
			});

			//

			//						$scope.listTest =[];
			//						  $scope.listTest = [
			//						          		       {id: '1', text: 'Collect'},
			//						         		       {id: '2', text: 'Prepaid'},
			//						         		       {id: '3', text: 'Third Party Collect'},
			//						         		     ];
			//						
			//						$scope.listTest.push($scope.termsOfPayment);





			//						$scope.checkBookingGate();
			//						$scope.checkBookingShippingInstruction();
			//						$scope.checkBookingBL()
		}


		$scope.checkBookingGateDO = function(DOnum) {
			$scope.checkBookingGateOutDO(DOnum);
		}

		$scope.checkBookingGateOutDO = function(DOnum) {

			$scope.quotation = {
				service: '',
				aol: '',
				origin: '',
				customer: '',
				salesPerson: '',
				vendor: '',
				attention: '',
				quotationDate: '',
				branch: '',
				aod: '',
				destination: '',
				shipper: '',
				salesType: '',
				carrier: '',
				termConditions: '',
				mode: '1',
				currency: '',
				term: '',
				type: 'Export',
				consignee: '',
				nominatedBy: '',
				validityDate: '',
				remarks: '',
				vessel: '',
				dimensionName: '',
				quotationDtl: [{ id: 0, conType: '', quantity: '', depot: '', allocDate: '' }],
				sealDtl: [{ id: 0, sealNo: '', sealFrom: '', sealTo: '', count: '' }]

			}


			//						var bookingNo = $location.search().bookingNo;
			$http.post($stateParams.tenantid + '/app/booking/getGateOutDO', $scope.deliveryOrderNum).success(function(datas) {
				$scope.conNoList = datas.getcontainer;
				$scope.quotation = datas.seaQuotationBean;
				$scope.quotation.quotationDtl = datas.lQuotationBean;
			}).error(function(datas) {

			});


		}
		$scope.checkBookingGateInDO = function(Donum) {


			var bookingNo = $location.search().bookingNo;

			$http.post($stateParams.tenantid + '/app/booking/getGateInDO', $scope.deliveryOrderNum).success(function(result) {

				$scope.isEdit = true;
				$scope.gateIn = result;
				if ($scope.gateIn) {

				}
				if (result.isEdit == false) {
					logger
						.logError("Please Try Again");
				} else {

				}
			}).error(function(data) {
			});


		}
		$scope.checkBookingGate = function() {
			$scope.checkBookingGateOut();
		}
		// GATE OUT -----------------

		$scope.checkBookingGateOut = function() {

			$scope.quotation = {
				service: '',
				aol: '',
				origin: '',
				customer: '',
				salesPerson: '',
				vendor: '',
				attention: '',
				quotationDate: '',
				branch: '',
				aod: '',
				destination: '',
				shipper: '',
				salesType: '',
				carrier: '',
				termConditions: '',
				mode: '1',
				currency: '',
				term: '',
				type: 'Export',
				consignee: '',
				nominatedBy: '',
				validityDate: '',
				remarks: '',
				vessel: '',
				dimensionName: '',
				gateOutNo: '',
				quotationDtl: [{ id: 0, conType: '', quantity: '', depot: '', allocDate: '', gateoutno: '', croNo: '', depot: '' }],
				sealDtl: [{ id: 0, sealNo: '', sealFrom: '', sealTo: '', count: '' }]

			}


			var bookingNo = $location.search().bookingNo;
			$http.post($stateParams.tenantid + '/app/booking/getGateOut', bookingNo).success(function(datas) {
				$scope.conNoList = datas.getcontainer;
				$scope.quotation = datas.seaQuotationBean;
				$scope.quotation.quotationDtl = datas.lQuotationBean;
			}).error(function(datas) {

			});


		}



		//--------------------- END -------------
		// GATE IN -----------------
		$scope.checkBookingGateIn = function() {


			var bookingNo = $location.search().bookingNo;

			$http.post($stateParams.tenantid + '/app/booking/getGateIn', bookingNo).success(function(result) {

				$scope.isEdit = true;
				$scope.gateIn = result;
				console.log("GateIN tab details",$scope.gateIn);
				if ($scope.gateIn) {

				}
				if (result.isEdit == false) {
					logger
						.logError("Please Try Again");
				} else {

				}
			}).error(function(data) {
			});


		}

		//--------------------- END -------------	

		$scope.checkBookingShippingInstruction = function() {
			//////////////////////////////////////////////////

			$scope.blNoData = {
				blNo: '',
				bookingNo: '',
				issuePlace: '',
				issueDate: '',
				onBoard: '',
				vslVoyage: '',
				receiptAt: '',
				pol: '',
				pod: '',
				pot: '',
				fpod: '',
				pod1: '',
				disPol: '',
				disPod: '',
				disFpod: '',
				disvessel: '',
				disvoyage: '',
				disPor: '',
				terms: '',
				noBls: 3,
				ref: '',
				mVoyage: '',
				loadType: '',
				service: '',
				client: '',
				jobNo: '',
				agent: '',
				remarks: '',
				shipment: '',
				status: '',
				released: '',
				messers: '',
				shippers: '',
				cnee: '',
				notify1: '',
				notify2: '',
				forwarder: '',
				shipperId: '',
				cneeId: '',
				notify1Id: '',
				notify2Id: '',
				forwarderId: '',
				mainCom: '',
				twgt: '',
				gwgt: '',
				nwgt: '',
				cbm: '',
				pkgs: '',
				goods: '',
				marks: '',
				imcoCharge: '',
				unCode: '',
				deliveryAgent: '',
				polSeq: '',
				podSeq: '',
				soc: false,
				detentionTariffType: '',
				addContainerStatus: true,
				blcntrDtlList: [
					{
						chargeList: []
					}
				],
				blpckDtlList: [{
					packageList: []
				}],
				blCharges: [],
				removeCntr: [],
				removeCntrCharge: [],
				removeCntrPckg: [],
				removeCharge: []

			};
			$scope.blNoData.blcntrDtlList = [];
			var bookingNo = $location.search().bookingNo;

			//							$http.post($stateParams.tenantid+ '/app/booking/getGateIn', bookingNo).success(function(result) {


			$http.post($stateParams.tenantid + '/app/booking/getShipMentOrder', bookingNo).success(function(result) {

				var data = [{ id: result.bookingNo, text: result.bookingNo }];
				$scope.bookingList = data;
				$scope.blNoData = result;



				$scope.isEdit = true;
				if ($scope.isEdit) {
					$http.post($stateParams.tenantid + '/api/shipmentorder/getContainerListdrop', $scope.blNoData).success(function(datas) {
						$scope.containerList = datas;
					});
				}
				else {
					$http.post($stateParams.tenantid + '/api/shipmentorder/getContainerListdrop', $scope.blNoData).success(function(datas) {
						$scope.containerList = datas;
					});
				}

			}).error(function(data) {
			});

		};

		$scope.checkOnBoard = function(voyage) {

			var onBoardNo = $stateParams.onBoardNo;
			$scope.id = $stateParams.onBoardNo;
			$scope.onBoard = {
				vessel: '',
				voyage: '',
				port: '',
				service: '',
				onBoardDate: '',
				slotOperator: '',
				containerDtl: [],
				count: []

			}

			$scope.slotList = [];
			$http.post($stateParams.tenantid + '/app/booking/getOnBoardDetails', voyage).success(function(data) {

				//					    $http.post($stateParams.tenantid+'/app/onBoard/getOnBoardDetails', onBoardNo).success(function(data) {
				$scope.onBoard.containerDtl = data.detailList
				$scope.onBoard.vessel = data.detailList[0].vessel;
				$scope.onBoard.voyage = data.detailList[0].voyage;
				$scope.onBoard.port = data.detailList[0].port;
				$scope.onBoard.onBoardDate = data.detailList[0].onBoardDate;
				$scope.onBoard.count = data.contList;
				$scope.portfromonboard = data.detailList[0].port;

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});






		}

		$scope.checkDischarge = function(voyage, port) {



			$scope.discharge = {
				vessel: '',
				voyage: '',
				port: '',
				terminal: '',
				arrivalDate: '',
				dischargeDate: '',
				detailDate: '',
				detailList: [],


			};

			$scope.detailList = {
				bookingNum: '',
				blNumber: '',
				customerName: '',
				containerNumber: '',
				containerType: '',
				isTransit: '',
				dischargeStatusDate: '',
				select1: false,
				disabled: false
			}







			$scope.isEdit = true;
			//						 $http.post($stateParams.tenantid+'/app/booking/getOnBoardDetails',voyage).success(function(data) {
			var bookingNo = $location.search().bookingNo;
			var fpod = $location.search().fpod;

			// $http.get($stateParams.tenantid+'/app/booking/discharge?voyage=' +voyage+'&port='+port).success(function(result) {
			$http.get($stateParams.tenantid + '/app/booking/dischargeFpod?bookingNo=' + bookingNo + '&fpod=' + fpod).success(function(result) {

				//	$http.post($stateParams.tenantid+ '/app/booking/dischargeNew',bookingNo).success(function(datas) {

				if (result.isEdit == false) {
					logger.logError("Please Try Again");
				} else {
					$scope.discharge = result;
					$scope.rowCollection = result.detailList;
					$scope.rowCollectionView = result.detailListforView;
				}

			}).error(function(data) {

			});


		}

		$scope.checkdeliveryOrder = function(blNumber) {


			var onBoardNo = $stateParams.onBoardNo;
			$scope.id = $stateParams.onBoardNo;
			$scope.onBoard = {
				vessel: '',
				voyage: '',
				port: '',
				service: '',
				onBoardDate: '',
				slotOperator: '',
				containerDtl: [],
				count: []

			}
             var bookingNo = $location.search().bookingNo;
			$scope.slotList = [];
			$http.post($stateParams.tenantid + '/app/booking/deiveryorder', bookingNo).success(function(result) {

				if (result.success == false) {
					logger.logError("Please Try Again");
				} else {

					$scope.deliveryorder = result;
					$scope.deliveryOrderNum = result.doNumber;

					if (result.doimport == "true") {
						$scope.deliveryorder.doimport = true;
					} else {
						$scope.deliveryorder.doimport = false;
					}

					if (result.reexport == "true") {
						$scope.deliveryorder.reexport = true;
					} else {
						$scope.deliveryorder.reexport = false;
					}

					if (result.transit == "true") {
						$scope.deliveryorder.transit = true;
					} else {
						$scope.deliveryorder.transit = false;
					}

					if (result.tempadmission == "true") {
						$scope.deliveryorder.tempadmission = true;
					} else {
						$scope.deliveryorder.tempadmission = false;
					}

					if (result.dfsa == "true") {
						$scope.deliveryorder.dfsa = true;
					} else {
						$scope.deliveryorder.dfsa = false;
					}

					if (result.fz == "true") {
						$scope.deliveryorder.fz = true;
					} else {
						$scope.deliveryorder.fz = false;
					}


					if (result.cdrcash == "true") {
						$scope.deliveryorder.cdrcash = true;
					} else {
						$scope.deliveryorder.cdrcash = false;
					}

					if (result.cdr == "true") {
						$scope.deliveryorder.cdr = true;
					} else {
						$scope.deliveryorder.cdr = false;
					}


					if (result.deposit == "true") {
						$scope.deliveryorder.deposit = true;
					} else {
						$scope.deliveryorder.deposit = false;
					}

					if (result.credit == "true") {
						$scope.deliveryorder.credit = true;
					} else {
						$scope.deliveryorder.credit = false;
					}

					if (result.stang == "true") {
						$scope.deliveryorder.stang = true;
					} else {
						$scope.deliveryorder.stang = false;
					}

					if (result.bankg == "true") {
						$scope.deliveryorder.bankg = true;
					} else {
						$scope.deliveryorder.bankg = false;
					}


					if (result.other == "true") {
						$scope.deliveryorder.other = true;
					} else {
						$scope.deliveryorder.other = false;
					}

					if (result.fit == "true") {
						$scope.deliveryorder.fit = true;
					} else {
						$scope.deliveryorder.fit = false;
					}


				}

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		}






		$scope.checkBookingBL = function() {


			$scope.rowCollectionFollowup = [];
			$scope.referralList = [];
			$scope.isEdit = false;

			$scope.tairDetailList = [];

			$scope.blNoData = {
				blNo: '',
				jobNo: '',
				issuePlace: '',
				issueDate: '',
				onBoard: '',
				vslVoyage: '',
				receiptAt: '',
				pol: '',
				pod: '',
				pot: '',
				fpod: '',
				disPol: '',
				disPod: '',
				disFpod: '',
				disvessel: '',
				disvoyage: '',
				disPor: '',
				terms: '',
				noBls: 3,
				ref: '',
				mVoyage: '',
				loadType: '',
				service: '',
				client: '',
				jobNo: '',
				agent: '',
				remarks: '',
				shipment: '',
				payer: '',
				status: '',
				released: '',
				messers: '',
				shippers: '',
				deliveryAgent: '',
				polSeq: '',
				podSeq: '',
				cnee: '',
				notify1: '',
				notify2: '',
				forwarder: '',
				maincom: 'SHIPPERS LOAD STOW AND COUNT',
				twgt: '',
				gwgt: '',
				nwgt: '',
				cbm: '',
				pkgs: '',
				goods: '',
				marks: '',
				shipperId: '',
				cneeId: '',
				notify1Id: '',
				notify2Id: '',
				forwarderId: '',
				unCode: '',
				imcoCharge: '',
				otherblno: '',
				blrelease: false,
				rfs: false,
				soc: false,
				multimodel: false,
				detentionTariff: true,
				printstatus: false,
				sailingstatus: false,
				checkNetWgt: false,
				blreleaseremeraks: '',
				count: '',
				rob: false,
				robVessel: '',
				robVoyage: '',
				robFpod: '',
				robPol: '',
				detentionTariffType: '',
				blcntrDtlrobPolrobPolList: [
					{
						chargeList: []
					}
				],
				blpckDtlList: [{
					packageList: []
				}],
				blCharges: [],
				removeCntr: [],
				removeCntrCharge: [],
				removeCntrPckg: [],
				removeCharge: []

			};
			$scope.blNoData.removeCntr = [];
			$scope.blNoData.removeCntrCharge = [];
			$scope.blNoData.removeCntrPckg = [];














			$scope.termsOfPayment = [
				{ id: '1', text: 'Collect' },
				{ id: '2', text: 'Prepaid' },
				{ id: '3', text: 'Third Party Collect' },
			];
			$scope.load = [
				{ id: 'FCL', text: 'FCL' },
				{ id: 'LCL', text: 'LCL' },
			];

			$scope.jobno = [
				{ id: '', text: '---select---' },
				{ id: 'J001', text: 'J001' },
				{ id: 'J002', text: 'J002' },
				{ id: 'J003', text: 'J003' },
			];

			$scope.statusList = [
				{ id: 'Hold', text: 'Hold' },
			];








			$scope.jobList = [];

			$scope.isEdit = true;
			//				     	  $http.get($stateParams.tenantid+ '/api/outWard/getCustomereditDropdown?blNo=' +blNo).success(function(data1) {
			//				     			$scope.customerList1 = data1;
			//
			//				     		});
			var bookingNo = $location.search().bookingNo;
			$http.get($stateParams.tenantid + '/api/outWard/getBL?bookingNo=' + bookingNo).success(function(result) {
				if (result.blNo == null || result.blNo == "") {
					logger.logError("BL not Allocated for your Booking No..!!");

				}
				$scope.BLnumber = result.blNo;
				$scope.voyage = result.vslVoyage;
				$scope.isEdit = true;
				if (result.goods != null && result.goods != '') {
					var text5 = result.goods;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.goods = text5;
				}
				if (result.shipper != null && result.shipper != '') {
					var text5 = result.shipper;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.shipper = text5;
				}
				if (result.cnee != null && result.cnee != '') {
					var text5 = result.cnee;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.cnee = text5;
				}
				if (result.notify1 != null && result.notify1 != '') {
					var text5 = result.notify1;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.notify1 = text5;
				}
				if (result.notify2 != null && result.notify2 != '') {
					var text5 = result.notify2;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.notify2 = text5;
				}
				if (result.forwarder != null && result.forwarder != '') {
					var text5 = result.forwarder;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.forwarder = text5;
				}
				if (result.marks != null && result.marks != '') {
					var text5 = result.marks;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.marks = text5;
				}
				$scope.blNoData.count = result.count;
				$scope.bltype = result.bltype;
				// alert("1 :"+result.printstatus +" 2:"+result.sailingstatus);
				if (result.userId != 'E0019' && result.userId != 'E0021' && result.userId != 'E0001') {
					if (result.printstatus == true) {
						$scope.isPrintLimitExceed = true;
						logger.logError("NOTE: BL print count limit exceeded. Data cannot be modified..!!");
					} else if (result.sailingstatus == true) {
						$scope.sailing = true;
						logger.logError("NOTE: Date Range Exceeded From Vessel Sailing..!!");
					}
				}
				$scope.jobList = [{ id: result.jobNo, text: result.jobNo }];
				if (result.terms == "1") {
					$scope.blNoData.terms = 'Collect';
				} else if (result.terms == "2") {
					$scope.blNoData.terms = 'Prepaid';
				} else if (result.terms == "3") {
					$scope.blNoData.terms = 'Third Party Collect';
				}
				$scope.blNoData = result;
				for (var i = 0; i < $scope.blNoData.blcntrDtlList.length; i++) {
					$scope.blNoData.blcntrDtlList[i].cntrNo = result.blcntrDtlList[i].containernumber.toString();
					$scope.blNoData.blcntrDtlList[i].type = result.blcntrDtlList[i].conType.toString();
				}

			}).error(function(data) {
			});

		}
		$scope.checkBookingFreightInv = function() {


			$scope.pendingBlList = [];
			$scope.invoiceData = {
				invoiceNo: '',
				blNo: '',
				billDate: '',
				customer: '',
				customerName: '',
				agent: '',
				agentName: '',
				vessel: '',
				vesselName: '',
				voyage: '',
				voyageName: '',
				bookingNo: '',
				total: 0,
				grandTotal: 0,
				quotation: '',
				exchangeRate: 1.0,
				currency: '',
				chargesDetails: [],
				detailList: []
			}

			var today = new Date();
			var dd = today.getDate();
			var mm = today.getMonth() + 1;

			var yyyy = today.getFullYear();
			if (dd < 10) {
				dd = '0' + dd;
			}
			if (mm < 10) {
				mm = '0' + mm;
			}
			var today = dd + '/' + mm + '/' + yyyy;
			//					$scope.invoiceData.billDate = today;

			//				    $http.get($stateParams.tenantid+'/app/invoice/pendingBlList').success(function(response) {
			//				        $scope.pendingBlList = response.list;
			//				    });

			var invoiceNo = $scope.BLnumber;

			if (invoiceNo != null && invoiceNo != undefined && invoiceNo != '') {
				//						  $http.post($stateParams.tenantid+ '/app/invoice/viewDetails',invoiceNo).success(function(data) {
				$http.post($stateParams.tenantid + '/app/booking/getfreightInv', invoiceNo).success(function(data) {

					if (data.success == true) {
						$scope.invoiceData = data.invoiceBean;
						$scope.invoiceData.chargesDetails = data.invoiceBean.detailList;
						//									$scope.invoiceData.billDate = today;
					} else {
						logger.logError("Invoice Not Allocated...");
					}
				});
			}
		}


		// Additional charges code

		
		$http.post($stateParams.tenantid + '/app/booking/getContainerType').success(function(data) {

			$scope.conTypeList = data;


		});

		$scope.uomList = [

			{ id: 'PER CTR', text: 'PER CTR' },
			{ id: 'PER DAY PER CTR', text: 'PER DAY PER CTR' },
			{ id: 'PER DAY PER MOVE', text: 'PER DAY PER MOVE' },
			{ id: 'PER CHASSIS', text: 'PER CHASSIS' },
			{ id: 'PER BL', text: 'PER BL' },
			{ id: 'PER DO', text: 'PER DO' }

		]

		$scope.contTypeList = [

			{ id: 'Freight', text: 'Freight' },
			{ id: 'Local', text: 'Origin' },
			{ id: 'LocalDest', text: 'Destination' }

		]

		$scope.addAdditionalRow = function() {
			var tempBoxData = {
				bookingDtlId: '',
				surcharge: '',
				chargeType: '',
				uom: '',
				conType: '',
				addchrgcurrency: '',
				addchrgtax: '',
				bookingrate: '',
				bookingqty: '',
				bookremarks: '',
				hazardous: false,
				isOog: false
			}
			$scope.bookingData.addchargeData.push(tempBoxData);
		}





		$scope.removeRow = function() {
			$scope.tablerow = [];
			for (var index = 0; index < 1; index++) {
				angular.forEach($scope.bookingData.addchargeData, function(row, index) {
					var check = row.select;

					if (check == undefined || check == "") {
						$scope.tablerow.push(row);
					} else if (index > 0) {
						$scope.bookingData.addchargeData = $scope.tablerow;

					}
				});
			}

		};

		$scope.cancelng = function() {
			ngDialog.close();
		}




	});




app.service("ListService", function($http, $q, $stateParams) {



	this.getMloList = function(pol) {
		var emptyList = $q.defer();


		$http.post($stateParams.tenantid + '/app/commonUtility/getMtyAvailable', pol).success(function(data) {
			emptyList.resolve(data);


		}).error(function(data) {

			emptyList.reject("Failed to get  List");

		});
		return emptyList.promise;
	}





	this.getDateInDDMMYYYY = function convert(str) {
		var date = new Date(str), mnth = ("0" + (date.getMonth() + 1)).slice(-2), day = ("0" + date.getDate()).slice(-2);
		return [day, mnth, date.getFullYear()].join("-");
	}
});
app.controller('quotationtableCtrl', function($scope, $http, $filter, logger, $stateParams) {/*
	 $scope.$watch('quotation.quotationDtl[trIndex].transactionType', function(newValue, oldValue) {
		 var id = newValue;
			$http.get($stateParams.tenantid+'/app/seaquotation/getServicePartnerListid?id='+ id).success(function(datas) {
				 $scope.serviceParnrDropList=datas.serviceParnrList;
			  
			}).error(function(data) {

			});
	  });
*/});

app.controller('routingtableCtrl', function($scope, $http, $filter, logger, $stateParams, $location) {
	$scope.tenant = $stateParams.tenantid;

	$scope.$watch('bookingData.routingData[trIndex1].vessel', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.post($stateParams.tenantid + '/app/commonUtility/getVoyageListByVessel', newValue).success(function(data) {
				$scope.bookingData.routingData[$scope.trIndex1].rVoyageList = data;
			});
		}

	});



	$scope.$watchCollection('[bookingData.routingData[trIndex1].vessel,bookingData.routingData[trIndex1].voyage,bookingData.routingData[trIndex1].toPort]', function(newValue, oldValue) {
		if (newValue[0] != '' && newValue[0] != undefined && newValue[1] != '' && newValue[1] != undefined && newValue[2] != '' && newValue[2] != undefined) {

			var trindex = $scope.trIndex1;
			$http.post($stateParams.tenantid + '/app/booking/getEta?vessel=' + newValue[0] + '&voyage=' + newValue[1] + '&toPort=' + newValue[2]).success(function(data) {


				$scope.bookingData.routingData[trindex].eta = data.bookingBean.etadate;





			});
		}
	});

});
app.controller('bookingdtlPartCtrl', function($scope, $http, $filter, logger,$stateParams,ngDialog) {
	
	$scope.$watchCollection('[bookingData.boxData[trIndex].cntrType]',function(newValue, oldValue) {
		 var k=0;
			if($scope.bookingData.boxData[$scope.trIndex].cntrType != null){
			 
			 for(var i=0; i < $scope.bookingData.boxData.length; i++){
					if(i != $scope.trIndex){
						if($scope.bookingData.boxData[i].cntrType != null &&  $scope.bookingData.boxData[i].cntrType != "" && $scope.bookingData.boxData[i].cntrType != undefined){
							
							if($scope.bookingData.boxData[i].cntrType ==  $scope.bookingData.boxData[$scope.trIndex].cntrType){
								$scope.bookingData.boxData[$scope.trIndex].cntrType='';
 								k++;
							}
						}
					}
				}
		 }
			
			if(k > 0){
				 logger.logError("Same container type not allowed to select!");
			}
		});
	
	
	$scope.$watchCollection('[bookingData.quotation, bookingData.boxData[trIndex].cntrType]',function(newValue, oldValue) {
		//if ($scope.isEdit == true) {
			if(newValue[0] !=null && newValue[0] !='' && newValue[1] != null && newValue[1] != ''){
				
				$http.post($stateParams.tenantid + '/app/booking/getContypeforQuote?quotationNo=' + newValue[0] + '&conType=' + newValue[1]).success(function(data) {
					if(data.success != undefined){
					if (data.boxList.length > 0) {
						//$scope.bookingData.boxData[$scope.trIndex].noOfBox = data.boxList[0].noOfBox ; 
						$scope.bookingData.boxData[$scope.trIndex].commodity = data.boxList[0].commodity ; 
						$scope.bookingData.boxData[$scope.trIndex].polfreeDays = data.boxList[0].polfreeDays ; 
						$scope.bookingData.boxData[$scope.trIndex].freeDays = data.boxList[0].freeDays ; 
						$scope.bookingData.boxData[$scope.trIndex].hazardous = data.boxList[0].hazardous ; 
						$scope.bookingData.boxData[$scope.trIndex].isOog = data.boxList[0].isOog ; 

					} else {
 						logger.logError('The selected container type is not available in RRR & Quotation.!!! ');
 						$scope.bookingData.boxData[$scope.trIndex].cntrType ='';
 					}
					}
				});
 
		 }
		//}
 			 
		});
	
	
	/*$scope.quotationEditChange = function(quotationNo){
		if ($scope.isEdit == true) {
			$http.post($stateParams.tenantid + '/app/quotation/edit', newValue).success(function(datas) {
				$scope.bookingData.quotationDtl = datas.lQuotationBean;
				$scope.bookingData.totalList = datas.totalList;
				$scope.bookingData.quotationDate = datas.seaQuotationBean.validTill;
			}).error(function(datas) {

			});

			}
		}*/

	

});


