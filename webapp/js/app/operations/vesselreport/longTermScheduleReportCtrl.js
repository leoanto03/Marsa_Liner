'use strict';
app
		.controller(
				'longTermScheduleReportCtrl',
				function($templateCache, $scope, $timeout, $rootScope, $http,
						logger, $log, ngDialog, $modal, $location, $sce,
						$filter, salesRptService) {

					$('#tb_fromDate').datetimepicker({
						format : 'DD/MM/YYYY',
						pickTime : false
					});

					$('#tb_toDate').datetimepicker({
						format : 'DD/MM/YYYY',
						pickTime : false
					});

					$("#pol").multiselect({
						maxHeight : 200,
						width : 412,
						includeSelectAllOption : true,
						disableIfEmpty : true,
					});

					$("#pod").multiselect({
						maxHeight : 200,
						width : 412,
						includeSelectAllOption : true,
						disableIfEmpty : true,
					});

					$("#multiselect-button").addClass(
							"width_100 input-sm line-height-5");

					$scope.serivceHublist = [];
					$scope.mktgFlaglist = [];

					$scope.mktgFlaglist.push('Consolidated');
					$scope.mktgFlaglist.push('DXB-MKTG');
					$scope.mktgFlaglist.push('SIN-MKTG');

					$scope.serivceHublist.push('Consolidated');
					$scope.serivceHublist.push('Dubai');
					$scope.serivceHublist.push('Singapore');

					$scope.longTermScheduleReport = {
						sector : '',
						vessel : '',
						voyage : '',
						pol : '',
						pod : '',
						slot : '',
						customer : '',
						serviceHub : 'Consolidated',
						mktgflag : 'Consolidated',
						fromDate : '',
						toDate : '',
						vessel_arrived_harbour : '',
						options : '',
						polList : [],
						podList : [],
						lpol : '',
						lpod : '',
						reportType : 'Y',
						reportOption : 'H'
					}

					/*
					 * $scope.salesRpt = { subGroupCode:'', companyCode:'',
					 * fromDate:'', toDate:'', acctHeadCode:'', filterCode:'',
					 * relatedParty:'N' };
					 */

					$scope.formreset = function() {
						$scope.clearReportView();
						$scope.cleardata('sector');
						$scope.longTermScheduleReport = {
							sector : '',
							vessel : '',
							voyage : '',
							pol : '',
							pod : '',
							slot : '',
							customer : '',
							serviceHub : 'Consolidated',
							mktgflag : 'Consolidated',
							fromDate : '',
							toDate : '',
							vessel_arrived_harbour : '',
							options : '',
							polList : [],
							podList : [],
							lpol : '',
							lpod : '',
							reportType : 'Y',
							reportOption : 'H'
						}
					};

					$scope.cleardata = function(id) {
						$timeout(function() {
							$("#" + id).multiselect('deselectAll', false);
							$("#" + id).multiselect('updateButtonText');
							$("#" + id).multiselect('rebuild');

						}, 2, false);
					}

					$scope.defaultsectorList = [];
					$scope.defaultvesselist = [];
					$scope.defaultvoyageList = [];

					$scope.getSectorList = function() {
						var url = 'app/commonUtility/getSector';
						$http
								.get(url)
								.success(
										function(data) {
											$scope.defaultsectorList = data.listsectorList;
											$scope.sectorList = data.lCommonUtilityBean;

											$timeout(
													function() { // You might
														// need this
														// timeout
														// to be
														// sure its
														// run after DOM render.
														$("#sector")
																.multiselect(
																		{
																			maxHeight : 200,
																			includeSelectAllOption : true,
																			selectAllText : 'Select All',
																			enableFiltering : true,
																			enableCaseInsensitiveFiltering : true,
																			filterPlaceholder : 'Search',
																			onChange : function(
																					element,
																					checked) {
																				console
																						.log(element);
																				var ct = "";
																				if ($scope.sectorList.length > 0) {
																					console
																							.log($scope.longTermScheduleReport.sector);
																					// $scope.longTermScheduleReport.sector
																					// =
																					// '';
																					angular
																							.forEach(
																									$scope.longTermScheduleReport.sector,
																									function(
																											item,
																											key) {
																										console
																												.log("sector")
																										console
																												.log(item);
																										if (ct == "") {
																											ct = item.id;
																										} else {
																											ct += ","
																													+ item.id;
																										}
																										$scope.longTermScheduleReport.sector = ct;
																										console
																												.log(" sector selected")
																										console
																												.log($scope.longTermScheduleReport.sector)
																									});
																				}

																				else {
																					$scope.sectorList = [];
																					$scope.sectorList = 'Select';
																				}
																			}
																		});
														$("#sector")
																.parent()
																.find(
																		'.btn-group #multiselect-button')
																.addClass(
																		'width_100 input-sm line-height-5');
													}, 2, false);
										}).error(function(data) {
									logger.logError("Error Please Try Again");
								});

					};

					$scope.getList = function() {
						$http.post('app/vesselReport/searchonhireDtl',
								$scope.vesselReport).success(
								function(response) {
									$scope.rowCollection = response;

								})
					};
					$scope.getList();

					$scope.reportOptionNames = {
						V : 'Long Term Schedule (Vertical)',
						H : 'Long Term Schedule (Horizontal)',
						VP : 'Vessel Position'
					};

					// What the chosen report still needs from the user. Long Term Schedule
					// needs Service + dates. Vessel Position needs no dates, and needs a
					// Service only for mailing (the Service picks the recipients).
					$scope.getMissingInputs = function(forMail) {
						var missing = [];
						var vesselPosition = $scope.longTermScheduleReport.reportOption == 'VP';
						if ((forMail || !vesselPosition) && $scope.getSelectedServices() == '') {
							missing.push('Service');
						}
						if (!vesselPosition) {
							if ($.trim($('#fromDate').val()) == '') {
								missing.push('From Date');
							}
							if ($.trim($('#toDate').val()) == '') {
								missing.push('To Date');
							}
						}
						return missing;
					};

					// Popup that tells the user what to do, instead of a bare error toast
					$scope.showInputsDialog = function(title, message, lines) {
						$scope.inputsDialog = {
							title : title,
							message : message,
							lines : lines
						};
						ngDialog.open({
							template : '<div class="modal-header mail-header h4">{{inputsDialog.title}}</div>'
									+ '<div class="modal-body"><p>{{inputsDialog.message}}</p>'
									+ '<ul><li class="text-danger font-bold" ng-repeat="line in inputsDialog.lines">{{line}}</li></ul></div>'
									+ '<div class="modal-footer"><button class="btn btn-primary" ng-click="closeThisDialog()">OK</button></div>',
							plain : true,
							scope : $scope
						});
					};

					$scope.askForInputs = function(missing, forMail, forView) {
						$scope.showInputsDialog('Select the required inputs',
								'Please select the following to ' + (forMail ? 'mail' : forView ? 'view' : 'export') + ' the '
										+ $scope.reportOptionNames[$scope.longTermScheduleReport.reportOption] + ' report:',
								missing);
					};

					$scope.buildReportRequest = function() {
						return {
							reportOption : $scope.longTermScheduleReport.reportOption,
							reportType : $scope.longTermScheduleReport.reportType,
							sector : $scope.getSelectedServices(),
							fromDate : $.trim($('#fromDate').val()),
							toDate : $.trim($('#toDate').val())
						};
					};

					// Publish & Send Mail: checks the inputs, then lists the Email Bank ids of
					// the selected service(s). The report itself is built at send time.
					$scope.sendMail = function() {
						var missing = $scope.getMissingInputs(true);
						if (missing.length > 0) {
							$scope.askForInputs(missing, true);
							return;
						}
						$scope.mailRequest = $scope.buildReportRequest();
						$scope.mailReportName = $scope.reportOptionNames[$scope.mailRequest.reportOption];
						$http.get('voyage/scheduleVoyage/getEmployeeEmail?service_code=' + encodeURIComponent($scope.mailRequest.sector))
								.success(function(datas) {
									$scope.employeeList = [];
									angular.forEach(datas.agentList, function(value) {
										$scope.employeeList.push(value);
									});
									if ($scope.employeeList.length == 0) {
										$scope.showInputsDialog('No email ids found',
												'No email ids are set up in the Email Bank for the selected service(s):',
												[ $scope.mailRequest.sector ]);
										return;
									}
									$scope.selectAll = false;
									$scope.mailData.selectedCountry = '';
									ngDialog.open({
										template : 'myModalContent',
										scope : $scope,
										filter : $filter
									});
								}).error(function() {
									logger.logError("Error loading email ids");
								});
					};

				     $scope.countryList = [];

				     $http.get('app/commonUtility/getCountryList').success(function(datas) {
				         $scope.countryList = datas; 
				     }).error(function(data) {
				         console.log("Error fetching country list for translation");
				     });

				    $scope.getCountryName = function(code) {
			    	    if ($scope.countryList && $scope.countryList.length > 0 && code) {
			    	        var country = $scope.countryList.find(function(item) {
			    	            return item.id == code.toString().trim();
			    	        });
			    	        
			    	        return country ? country.text : code; 
			    	    }
			    	    return code;
			    	};
			    	
			        $scope.mailData = {
			        	    selectedCountry: ''
			        	};
			        
			        $scope.mailData.selectedCountry = '';
			        $scope.countryFilter = function(item){

			            if(!$scope.mailData.selectedCountry){
			                return true;
			            }

			            return item.countryCode === $scope.mailData.selectedCountry;
			        };

					$scope.selectAll = false;

					// Select all ticks only the ids visible under the country filter
					$scope.toggleSelectAll = function(isChecked) {
						angular.forEach($scope.employeeList, function(emp) {
							if ($scope.countryFilter(emp)) {
								emp.checked = isChecked;
							}
						});
					};

					$scope.onRowSelectionChange = function() {

						$scope.$evalAsync(function() {

							var allSelected = true;

							angular.forEach($scope.employeeList, function(emp) {
								if ($scope.countryFilter(emp) && !emp.checked) {
									allSelected = false;
								}
							});

							$scope.selectAll = allSelected;
						});
					};

					$scope.checkMail = function(emailIds) {
						var ids = [];
						var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
						var isValid = true;

						// CLEAN INPUT WITHOUT CHANGING YOUR LOGIC
						emailIds = emailIds.trim().replace(/^"+|"+$/g, '');

						if (emailIds.indexOf(',') != -1) {
							ids = emailIds.split(',');
							for ( var index in ids) {

								// CLEAN EACH ITEM (THIS FIXES YOUR ISSUE)
								var email = ids[index].trim().replace(
										/^"+|"+$/g, '');

								if (!regex.test(email)) {
									isValid = false;
									break;
								}
							}
						} else {

							// CLEAN SINGLE EMAIL
							emailIds = emailIds.trim().replace(/^"+|"+$/g, '');

							isValid = regex.test(emailIds);
						}

						return isValid;
					};

					// OK in the recipients popup: the server builds the chosen report afresh and mails it
					$scope.mailConform = function() {
						var isValidEmail = true;
						var mailIds = [];
						angular.forEach($scope.employeeList, function(value) {
							if (value.checked == true) {
								if (value.emailId && $scope.checkMail(value.emailId)) {
									angular.forEach(value.emailId.split(','), function(email) {
										email = $.trim(email).replace(/^"+|"+$/g, '');
										if (email != '' && mailIds.indexOf(email) == -1) {
											mailIds.push(email);
										}
									});
								} else {
									isValidEmail = false;
								}
							}
						});

						if (!isValidEmail) {
							logger.logError("Please enter valid mail id");
							return;
						}
						if (mailIds.length == 0) {
							logger.logError("Please select at least one email id");
							return;
						}

						var req = angular.copy($scope.mailRequest);
						req.mailIds = mailIds;
						$scope.mailSending = true;
						$http.post('app/longTermScheduleReport/sendMail', req).success(function(data) {
							$scope.mailSending = false;
							if (data.success == true) {
								ngDialog.closeAll();
								logger.logSuccess(data.message ? data.message : 'Mail sent successfully.');
							} else {
								logger.logError(data.message ? data.message : 'Mail not sent.');
							}
						}).error(function() {
							$scope.mailSending = false;
							logger.logError("Error Please Try Again");
						});
					};

					// View Report: shows on screen what Export Excel would contain
					var viewRequestNo = 0;

					$scope.clearReportView = function() {
						viewRequestNo++; // a reply still on its way belongs to the old inputs
						$scope.reportView = null;
						$scope.viewLoading = false;
					};

					$scope.viewReport = function() {
						var missing = $scope.getMissingInputs(false);
						if (missing.length > 0) {
							$scope.askForInputs(missing, false, true);
							return;
						}
						$scope.clearReportView();
						var requestNo = viewRequestNo;
						$scope.viewLoading = true;
						$http.post('app/longTermScheduleReport/viewReport', $scope.buildReportRequest()).success(function(data) {
							if (requestNo != viewRequestNo) {
								return;
							}
							$scope.viewLoading = false;
							if (data.success == true) {
								$scope.reportView = data;
							} else {
								logger.logError(data.message ? data.message : "No Records Found");
							}
						}).error(function() {
							if (requestNo != viewRequestNo) {
								return;
							}
							$scope.viewLoading = false;
							logger.logError("Error Please Try Again");
						});
					};

					// Same leg colouring rules as the Excel export
					$scope.legClass = function(value) {
						var text = value || '';
						var dash = text.indexOf('-') != -1;
						return {
							'lts-w' : dash && text.indexOf('W') != -1,
							'lts-e' : dash && text.indexOf('W') == -1 && text.indexOf('E') != -1,
							'lts-next' : text.indexOf('zzz999') != -1
						};
					};

					$scope.cellText = function(value) {
						return (value || '').replace('zzz999', '');
					};

					$scope.$watchGroup([ 'longTermScheduleReport.reportOption', 'longTermScheduleReport.reportType' ],
							$scope.clearReportView);

					// Service and dates are changed by jQuery widgets, outside Angular
					$('#sector, #fromDate, #toDate, #tb_fromDate, #tb_toDate').on('change dp.change input', function() {
						$scope.$evalAsync($scope.clearReportView);
					});

					// Single Export button: the Report radio decides what is exported
					$scope.exportReport = function() {
						var missing = $scope.getMissingInputs(false);
						if (missing.length > 0) {
							$scope.askForInputs(missing, false);
							return;
						}
						var req = $scope.buildReportRequest();
						var separate = req.reportType != 'N';
						var url, fileName;
						if (req.reportOption == 'VP') {
							url = 'ExportExcelVesselPosition';
							fileName = 'VesselPositionReport.xlsx';
						} else if (req.reportOption == 'V') {
							url = separate ? 'ExportExcelLongTermSchedule' : 'ExportExcelLongTermScheduleCons';
							fileName = 'LongTermScheduleReport.xlsx';
						} else {
							url = separate ? 'ExportExcelHorizontalLongTermSchedule' : 'ExportExcelHorizontalLongTermScheduleCons';
							fileName = 'LongTermScheduleReport.xlsx';
						}
						$http.post('app/longTermScheduleReport/' + url, req).success(function(data) {
							if (data.success == true) {
								$scope.downloadExport(fileName);
								logger.logSuccess("Exported successfully!");
							} else {
								logger.logError(data.message ? data.message : "No Records Found");
							}
						}).error(function(data) {
							logger.logError("Error Please Try Again");
						});
					};

					// ?t= stops the browser serving a cached copy of the fixed file name
					$scope.downloadExport = function(fileName) {
						var link = document.createElement('a');
						link.href = 'filePath/' + fileName + '?t=' + new Date().getTime();
						link.download = fileName;
						document.body.appendChild(link);
						link.click();
						document.body.removeChild(link);
					};

					$.fn.simulateClick = function() {
						return this.each(function() {
							if ('createEvent' in document) {
								var doc = this.ownerDocument, evt = doc
										.createEvent('MouseEvents');
								evt.initMouseEvent('click', true, true,
										doc.defaultView, 1, 0, 0, 0, 0, false,
										false, false, false, 0, null);
								this.dispatchEvent(evt);
							} else {
								this.click(); // IE
							}
						});
					}

					// Service codes ticked in the Service multiselect, read from the
					// dropdown itself (the model can be left stale after a deselect).
					// Nothing ticked = all services.
					$scope.getSelectedServices = function() {
						var codes = [];
						$('#sector option:selected').each(function() {
							var label = $.trim($(this).text());
							angular.forEach($scope.sectorList, function(item) {
								if (item.sectorName == label && codes.indexOf(item.id) == -1) {
									codes.push(item.id);
								}
							});
						});
						return codes.join(',');
					};

					$scope.getVesselList = function() {
						// Get Vessel dropDown
						var formCode = $('#form_code_id').val();
						$http.post('portCosting/vessel', formCode).success(
								function(data) {
									$scope.defaultvesselist = data.vesselList;
									$scope.vesselist = data.vesselList;
								});
					};

					$scope.getVesselList();

					$scope.getSectorList();

					$scope.voyagePortList = [];
					$scope.getDefaultPort = function() {
						salesRptService.defaultPort().then(
								function(result) {
									/*
									 * $scope.voyagePortList =
									 * result.data.listPodList;
									 * $scope.voyagePortList =
									 * result.data.listPolList;
									 */

									angular.forEach(result.data.listPolList,
											function(value, key) {
												$scope.voyagePortList
														.push(value.id);
											});

									$timeout(function() {
										$('#pol').multiselect('deselectAll',
												false);
										$('#pol').multiselect(
												'updateButtonText');
										$("#pol").multiselect('rebuild');
									}, 2, false);

									$timeout(function() {
										$('#pod').multiselect('deselectAll',
												false);
										$('#pod').multiselect(
												'updateButtonText');
										$("#pod").multiselect('rebuild');
									}, 2, false);

								});

					}
					
					$scope.getDefaultPort();

					$scope.$watch('vesselReport.vessel', function(newValue,
							oldValue) {
						if (newValue != '' && newValue != undefined) {
							$scope.getVoyage(newValue.id);
							$scope.voyage = '';
						} else {
							$scope.voyageList = $scope.defaultvoyageList;
							$scope.voyage = '';
							$scope.vesselReport.voyage = ''
						}
					});
					$scope.$watch('vessel', function(newValue, oldValue) {
						if (newValue != '' && newValue != undefined) {

						} else {
							$scope.voyage = '';
							$scope.vesselReport.voyage = ''
						}
					});
					$scope.$watch('voyage', function(newValue, oldValue) {
						if (newValue != '' && newValue != undefined) {
							$scope.getVessel(newValue.id);
							$scope.getVoyagePort(newValue);
							// $scope.getfetchingActivityService(newValue.id);
						} else {
							$scope.vessel = '';
							$scope.vesselReport.vessel = '';
							$scope.voyageList = $scope.defaultvoyageList;
						}
					});

					salesRptService.dropDownList().then(function(result) {
						$scope.defaultvoyageList = result.data.voyageList;
						$scope.voyageList = result.data.voyageList;
						$scope.slotList = result.data.slotList;
						$scope.customerList = result.data.slotList;

					});

					salesRptService.dropDownCustList().then(function(result) {
						$scope.customerList = result.data.custList;

					});

					$scope.getVoyage = function(vesselCode) {
						salesRptService.voyageList(vesselCode).then(
								function(result) {
									$scope.voyageList = result.data;
								});

					}

					$scope.getVoyagePort = function(voyageCode) {
						salesRptService.port(voyageCode).then(
								function(result) {
									/*
									 * $scope.voyagePortList =
									 * result.data.listPodList;
									 * $scope.voyagePortList =
									 * result.data.listPolList;
									 */
									$scope.voyagePortList = [];
									angular.forEach(result.data.listPolList,
											function(value, key) {
												$scope.voyagePortList
														.push(value.id);
											});

									$timeout(function() {
										$('#pol').multiselect('deselectAll',
												false);
										$('#pol').multiselect(
												'updateButtonText');
										$("#pol").multiselect('rebuild');
									}, 2, false);

									$timeout(function() {
										$('#pod').multiselect('deselectAll',
												false);
										$('#pod').multiselect(
												'updateButtonText');
										$("#pod").multiselect('rebuild');
									}, 2, false);

								});

					}

					$scope.getDropDownList = function() {
						$http
								.get('app/commonUtility/getPortList')
								.success(
										function(datas) {
											$scope.polList = datas;

											$timeout(
													function() {
														$("#lpol")
																.multiselect(
																		{
																			maxHeight : 200,
																			includeSelectAllOption : true,
																			selectAllText : 'Select All',
																			enableFiltering : true,
																			enableCaseInsensitiveFiltering : true,
																			filterPlaceholder : 'Search',
																			onChange : function(
																					element,
																					checked) {
																				debugger;
																				var ct = "";
																				if ($scope.polList.length > 0) {
																					$scope.vesselReport.pol = '';
																					angular
																							.forEach(
																									$scope.vesselReport.lpolList,
																									function(
																											item,
																											key) {
																										if (ct == "") {
																											ct = "'"
																													+ item.id
																													+ "'";
																										} else {
																											ct += ",'"
																													+ item.id
																													+ "'";
																										}
																										$scope.vesselReport.pol = ct;
																									});
																				} else {
																					$scope.vesselReport.pol = '';
																				}
																			}
																		});
														$("#lpol")
																.parent()
																.find(
																		'.btn-group #multiselect-button')
																.addClass(
																		'width_100 input-sm line-height-5');

													}, 2, false);

											$timeout(
													function() {
														$("#lpod")
																.multiselect(
																		{
																			maxHeight : 200,
																			includeSelectAllOption : true,
																			selectAllText : 'Select All',
																			enableFiltering : true,
																			enableCaseInsensitiveFiltering : true,
																			filterPlaceholder : 'Search',
																			onChange : function(
																					element,
																					checked) {
																				debugger;
																				var ct = "";
																				if ($scope.polList.length > 0) {
																					$scope.vesselReport.pod = '';
																					angular
																							.forEach(
																									$scope.vesselReport.lpod,
																									function(
																											item,
																											key) {
																										if (ct == "") {
																											ct = "'"
																													+ item.id
																													+ "'";
																										} else {
																											ct += ",'"
																													+ item.id
																													+ "'";
																										}
																										$scope.vesselReport.pod = ct;
																									});
																				} else {
																					$scope.vesselReport.pod = '';
																				}
																			}
																		});
														$("#lpod")
																.parent()
																.find(
																		'.btn-group #multiselect-button')
																.addClass(
																		'width_100 input-sm line-height-5');

													}, 2, false);
										}).error(function(data) {
								});

					}
					$scope.getDropDownList();

					$scope.getVessel = function(voyageCode) {
						salesRptService.vessel(voyageCode).then(
								function(result) {
									$scope.vessel = result.data[0].id;
								});
					}

					$scope.dataLoopCount = 0;
					$scope.offsetCount = 0;
					$scope.limitCount = 1000;
					$scope.rowCollection = [];
					$scope.displayedCollection = [];
					$scope.itemsByPage = 150;
					$scope.subGroupList = [];
					$scope.companyList = [];
					$scope.fileName = '';

					$scope.getDropDownList = function() {
						$http.get('app/salesRpt/getSubGroupList').success(
								function(data) {
									$scope.subGroupList = data;
								}).error(function(data) {
						});

						$http.get('app/salesRpt/getCompanyList').success(
								function(data) {
									$scope.companyList = data;
								}).error(function(data) {
						});
					};

					$scope.getDropDownList();

					$scope.submit = function() {
						if ($scope.isRelatedParty)
							$scope.splitRelatedParty();
						else
							$scope.viewTrialBalanceReport();
					}

					$scope.viewTrialBalanceReport = function() {
						debugger;

						$scope.salesRpt.fromDate = $('#fromDate').val();
						$scope.salesRpt.toDate = $('#toDate').val();
						if ($scope.salesRpt.toDate != ''
								&& $scope.salesRpt.fromDate != ''
								&& $scope.salesRpt.companyCode != '') {
							$http
									.post('app/salesRpt/getTrialBalanceReport',
											$scope.salesRpt)
									.success(
											function(data) {
												if (data.success) {
													debugger;
													console
															.log(data.lTrialBalanceSGLevelList);
													$("#salesRptGrid").jqGrid(
															'clearGridData');
													$scope
															.populateTrialBalanceGrid(data.lTrialBalanceSGLevelList);
												} else {

												}

											})
									.error(
											function(data) {
												logger
														.logError("Error Please Try Again");
											});
						} else {
							if (($scope.salesRpt.toDate == '' || $scope.salesRpt.fromDate == '')
									&& $scope.salesRpt.companyCode == '')
								logger
										.logError("Please select Company and valid date range");
							else if ($scope.salesRpt.companyCode == '')
								logger.logError("Please select Company");
							else if ($scope.salesRpt.toDate == ''
									&& $scope.salesRpt.fromDate == '')
								logger
										.logError("Please select valid date range");
						}
					};

					$scope.splitRelatedParty = function() {
						debugger;
						$scope.salesRpt.relatedParty = 'Y';
						$scope.salesRpt.fromDate = $('#fromDate').val();
						$scope.salesRpt.toDate = $('#toDate').val();
						if ($scope.salesRpt.toDate != ''
								&& $scope.salesRpt.fromDate != ''
								&& $scope.salesRpt.companyCode != '') {
							$http
									.post(
											'app/salesRpt/getTrialBalanceReportRPSplitup',
											$scope.salesRpt)
									.success(
											function(data) {
												if (data.success) {
													debugger;
													console
															.log(data.lTrialBalanceSGLevelList);
													$("#salesRptGrid").jqGrid(
															'clearGridData');
													$scope
															.populateTrialBalanceGrid(data.lTrialBalanceSGLevelList);
												} else {

												}

											})
									.error(
											function(data) {
												logger
														.logError("Error Please Try Again");
											});
						} else {
							if (($scope.salesRpt.toDate == '' || $scope.salesRpt.fromDate == '')
									&& $scope.salesRpt.companyCode == '')
								logger
										.logError("Please select Company and valid date range");
							else if ($scope.salesRpt.companyCode == '')
								logger.logError("Please select Company");
							else if ($scope.salesRpt.toDate == ''
									&& $scope.salesRpt.fromDate == '')
								logger
										.logError("Please select valid date range");
						}
					};

					$scope.exportExcel = function(salesRpt) {

						console.log("Check 0 ");
						console.log(salesRpt);

						$scope.salesRpt.fromDate = $('#fromDate').val();
						$scope.salesRpt.toDate = $('#toDate').val();
						if ($scope.salesRpt.vessel != null
								&& $scope.salesRpt.vessel != undefined
								&& $scope.salesRpt.vessel != '') {
							$scope.salesRpt.vessel = $scope.salesRpt.vessel.id;
						}
						if ($scope.salesRpt.voyage != null
								&& $scope.salesRpt.voyage != undefined
								&& $scope.salesRpt.voyage != '') {
							$scope.salesRpt.voyage = $scope.salesRpt.voyage.id;
						}
						/*
						 * if ($scope.salesRpt.pol != null &&
						 * $scope.salesRpt.pol != undefined &&
						 * $scope.salesRpt.pol != '') { //$scope.salesRpt.pol =
						 * $scope.salesRpt.pol.id;
						 * $scope.salesRpt.polList=$scope.salesRpt.pol; } if
						 * ($scope.salesRpt.pod != null && $scope.salesRpt.pod !=
						 * undefined && $scope.salesRpt.pod != '') {
						 * //$scope.salesRpt.pod = $scope.salesRpt.pod.id;
						 * $scope.salesRpt.podList=$scope.salesRpt.pod; }
						 */
						$scope.salesRpt.options = 'both';

						// if($scope.salesRpt.toDate !='' &&
						// $scope.salesRpt.fromDate != ''){
						$http.post('app/salesRpt/exportToExcel',
								$scope.salesRpt).success(function(data) {
							if (data) {

								$scope.fileName = data.fileName + '.zip';
								$timeout(function() {
									$("#RPTExport").bind('click', function() {
									});
									$('#RPTExport').simulateClick('click');
								}, 200);

								logger.logSuccess("Exported successfully!");

							} else {
								logger.logSuccess("Failed to export");
							}

						}).error(function(data) {
							logger.logError("Error Please Try Again");
						});
						/*
						 * }else{ if(($scope.salesRpt.toDate =='' ||
						 * $scope.salesRpt.fromDate == '') &&
						 * $scope.salesRpt.companyCode =='')
						 * logger.logError("Please select Company and valid date
						 * range"); else if($scope.salesRpt.companyCode =='')
						 * logger.logError("Please select Company"); else
						 * if($scope.salesRpt.toDate =='' &&
						 * $scope.salesRpt.fromDate == '')
						 * logger.logError("Please select valid date range"); }
						 */
						$scope.getVesselList();
						$scope.getDefaultPort();
					}
					$scope.oldExportExcel = function(salesRpt) {

						console.log("Check 0 ");
						console.log(salesRpt);

						$scope.salesRpt.fromDate = $('#fromDate').val();
						$scope.salesRpt.toDate = $('#toDate').val();
						if ($scope.salesRpt.vessel != null
								&& $scope.salesRpt.vessel != undefined
								&& $scope.salesRpt.vessel != '') {
							$scope.salesRpt.vessel = $scope.salesRpt.vessel.id;
						}
						if ($scope.salesRpt.voyage != null
								&& $scope.salesRpt.voyage != undefined
								&& $scope.salesRpt.voyage != '') {
							$scope.salesRpt.voyage = $scope.salesRpt.voyage.id;
						}
						/*
						 * if ($scope.salesRpt.pol != null &&
						 * $scope.salesRpt.pol != undefined &&
						 * $scope.salesRpt.pol != '') { //$scope.salesRpt.pol =
						 * $scope.salesRpt.pol.id;
						 * $scope.salesRpt.polList=$scope.salesRpt.pol; } if
						 * ($scope.salesRpt.pod != null && $scope.salesRpt.pod !=
						 * undefined && $scope.salesRpt.pod != '') {
						 * //$scope.salesRpt.pod = $scope.salesRpt.pod.id;
						 * $scope.salesRpt.podList = $scope.salesRpt.pod; }
						 */

						$scope.salesRpt.options = 'old';
						// if($scope.salesRpt.toDate !='' &&
						// $scope.salesRpt.fromDate != ''){
						$http.post('app/salesRpt/exportToExcel',
								$scope.salesRpt).success(function(data) {
							if (data) {

								$scope.fileName = data.fileName + '.zip';
								$timeout(function() {
									$("#RPTExport").bind('click', function() {
									});
									$('#RPTExport').simulateClick('click');
								}, 200);

								logger.logSuccess("Exported successfully!");
							} else {
								logger.logSuccess("Failed to export");
							}

						}).error(function(data) {
							logger.logError("Error Please Try Again");
						});
						/*
						 * }else{ if(($scope.salesRpt.toDate =='' ||
						 * $scope.salesRpt.fromDate == '') &&
						 * $scope.salesRpt.companyCode =='')
						 * logger.logError("Please select Company and valid date
						 * range"); else if($scope.salesRpt.companyCode =='')
						 * logger.logError("Please select Company"); else
						 * if($scope.salesRpt.toDate =='' &&
						 * $scope.salesRpt.fromDate == '')
						 * logger.logError("Please select valid date range"); }
						 */
						$scope.getVesselList();
						$scope.getDefaultPort();
					}

					$scope.newExportExcel = function(salesRpt) {

						console.log("Check 0 ");
						console.log(salesRpt);

						$scope.salesRpt.fromDate = $('#fromDate').val();
						$scope.salesRpt.toDate = $('#toDate').val();
						if ($scope.salesRpt.vessel != null
								&& $scope.salesRpt.vessel != undefined
								&& $scope.salesRpt.vessel != '') {
							$scope.salesRpt.vessel = $scope.salesRpt.vessel.id;
						}
						if ($scope.salesRpt.voyage != null
								&& $scope.salesRpt.voyage != undefined
								&& $scope.salesRpt.voyage != '') {
							$scope.salesRpt.voyage = $scope.salesRpt.voyage.id;
						}

						$scope.salesRpt.options = 'new';
						// if($scope.salesRpt.toDate !='' &&
						// $scope.salesRpt.fromDate != ''){
						$http.post('app/salesRpt/exportToExcel',
								$scope.salesRpt).success(function(data) {
							if (data) {

								$scope.fileName = data.fileName + '.zip';
								$timeout(function() {
									$("#RPTExport").bind('click', function() {
									});
									$('#RPTExport').simulateClick('click');
								}, 200);

								logger.logSuccess("Exported successfully!");

								$scope.salesRpt = {
									sector : '',
									vessel : '',
									voyage : '',
									pol : '',
									pod : '',
									slot : '',
									serviceHub : 'Consolidated',
									fromDate : '',
									toDate : '',
									options : '',
									polList : [],
									podList : []
								}

							} else {
								logger.logSuccess("Failed to export");
							}

						}).error(function(data) {
							logger.logError("Error Please Try Again");
						});
						/*
						 * }else{ if(($scope.salesRpt.toDate =='' ||
						 * $scope.salesRpt.fromDate == '') &&
						 * $scope.salesRpt.companyCode =='')
						 * logger.logError("Please select Company and valid date
						 * range"); else if($scope.salesRpt.companyCode =='')
						 * logger.logError("Please select Company"); else
						 * if($scope.salesRpt.toDate =='' &&
						 * $scope.salesRpt.fromDate == '')
						 * logger.logError("Please select valid date range"); }
						 */
						$scope.defaultvesselist = [];
						$scope.defaultvoyageList = [];
						$scope.getVesselList();
						$scope.getDefaultPort();

					}

					$scope.exportTBExcelRPSplitup = function() {
						debugger;
						$scope.salesRpt.fromDate = $('#fromDate').val();
						$scope.salesRpt.toDate = $('#toDate').val();
						if ($scope.salesRpt.toDate != ''
								&& $scope.salesRpt.fromDate != ''
								&& $scope.salesRpt.companyCode != '') {
							$http
									.post('app/salesRpt/exportTBExcelSplitRP',
											$scope.salesRpt)
									.success(
											function(data) {
												if (data) {
													debugger;
													/*
													 * $("#TBExport").bind('click',
													 * function() { });
													 * $('#TBExport').simulateClick('click');
													 */
													$(document)
															.ready(
																	function() {
																		$(
																				'#RPTExport')
																				.click();
																	});

													logger
															.logSuccess("Exported successfully!");
												} else {
													logger
															.logSuccess("Failed to export");
												}

											})
									.error(
											function(data) {
												logger
														.logError("Error Please Try Again");
											});
						} else {
							if (($scope.salesRpt.toDate == '' || $scope.salesRpt.fromDate == '')
									&& $scope.salesRpt.companyCode == '')
								logger
										.logError("Please select Company and valid date range");
							else if ($scope.salesRpt.companyCode == '')
								logger.logError("Please select Company");
							else if ($scope.salesRpt.toDate == ''
									&& $scope.salesRpt.fromDate == '')
								logger
										.logError("Please select valid date range");
						}
					}

					$.fn.simulateClick = function() {
						return this.each(function() {
							if ('createEvent' in document) {
								var doc = this.ownerDocument, evt = doc
										.createEvent('MouseEvents');
								evt.initMouseEvent('click', true, true,
										doc.defaultView, 1, 0, 0, 0, 0, false,
										false, false, false, 0, null);
								this.dispatchEvent(evt);
							} else {
								this.click(); // IE
							}
						});
					}

					$scope.populateTrialBalanceGrid = function(sgListData) {
						debugger;
						var data = [];
						$("#salesRptGrid")
								.jqGrid(
										{
											data : sgListData,
											datatype : "local",
											multiboxonly : true,
											autowidth : true,
											height : '100%',
											rowList : [ 10, 20, 30 ],
											multiselect : false,
											loadonce : true,
											gridview : true,
											colNames : [ 'Sub Group Head Code',
													'Sub Group Head Name',
													'Debit', 'Credit',
													'Balance', 'Related Party' ],
											colModel : [ {
												name : 'subGroupCode',
												index : 'subGroupCode',
												width : 80,
												align : "left",
												searchoptions : {
													sopt : [ 'cn' ]
												},
												classes : 'level_class1'
											}, {
												name : 'subGroupName',
												index : 'subGroupName',
												width : 80,
												align : "left",
												searchoptions : {
													sopt : [ 'cn' ]
												},
												hidden : false,
												classes : 'level_class1'
											}, {
												name : 'debitAmount',
												index : 'debitAmount',
												width : 80,
												align : "right",
												searchoptions : {
													sopt : [ 'cn' ]
												},
												hidden : false,
												classes : 'level_class1'
											}, {
												name : 'creditAmount',
												index : 'creditAmount',
												width : 80,
												align : "right",
												searchoptions : {
													sopt : [ 'cn' ]
												},
												hidden : false,
												classes : 'level_class1'
											}, {
												name : 'currentBalance',
												index : 'currentBalance',
												width : 80,
												align : "right",
												searchoptions : {
													sopt : [ 'cn' ]
												},
												hidden : false,
												classes : 'level_class1'
											}, {
												name : 'relatedParty',
												index : 'relatedParty',
												width : 80,
												align : "right",
												searchoptions : {
													sopt : [ 'cn' ]
												},
												hidden : true,
												classes : 'level_class1'
											}, ],
											pager : "#plReportGridPage",
											viewrecords : true,
											ignoreCase : true,
											subGrid : true,
											subGridOptions : {
												"plusicon" : 'ui-icon-plus',
												"minusicon" : 'ui-icon-minus'
											},
											footerrow : true,

											loadComplete : function() {
												var $grid = $('#salesRptGrid');
												var credit = $grid.jqGrid(
														'getCol',
														'creditAmount', false,
														'sum');
												var debit = $grid.jqGrid(
														'getCol',
														'debitAmount', false,
														'sum');
												var difference = debit - credit;
												$(this)
														.jqGrid(
																'footerData',
																'set',
																{
																	subGroupName : 'Total',
																	creditAmount : credit,
																	debitAmount : debit,
																	currentBalance : difference
																});

												var celValue = $(
														'#salesRptGrid')
														.getCol('subGroupCode',
																true);
												var grid = $('#salesRptGrid');
												if (celValue != undefined) {
													debugger;
													for (var i = 0; i < celValue.length; i++) {
														var highlightid = celValue[i].id;
														var highlightvalue = celValue[i].value;
														if (highlightvalue == "RELATED PARTY") {
															$("#salesRptGrid")
																	.jqGrid(
																			'setCell',
																			highlightid,
																			"subGroupCode",
																			"",
																			{
																				'background-color' : '#FFFF00',
																				'color' : '#000000',
																				'background-image' : 'none',
																				'opacity' : '0.75'
																			});
															$("#salesRptGrid")
																	.jqGrid(
																			'setCell',
																			highlightid,
																			"subGroupName",
																			"",
																			{
																				'background-color' : '#FFFF00',
																				'color' : '#FFFF00',
																				'background-image' : 'none',
																				'opacity' : '0.75'
																			});
															$("#salesRptGrid")
																	.jqGrid(
																			'setCell',
																			highlightid,
																			"debitAmount",
																			"",
																			{
																				'background-color' : '#FFFF00',
																				'color' : '#FFFF00',
																				'background-image' : 'none',
																				'opacity' : '0.75'
																			});
															$("#salesRptGrid")
																	.jqGrid(
																			'setCell',
																			highlightid,
																			"creditAmount",
																			"",
																			{
																				'background-color' : '#FFFF00',
																				'color' : '#FFFF00',
																				'background-image' : 'none',
																				'opacity' : '0.75'
																			});
															$("#salesRptGrid")
																	.jqGrid(
																			'setCell',
																			highlightid,
																			"currentBalance",
																			"",
																			{
																				'background-color' : '#FFFF00',
																				'color' : '#FFFF00',
																				'background-image' : 'none',
																				'opacity' : '0.75'
																			});
															$("#salesRptGrid")
																	.jqGrid(
																			'setCell',
																			highlightid,
																			"creditAmount",
																			"");
															$(
																	'tr#'
																			+ highlightid,
																	grid)
																	.children(
																			"td.sgcollapsed")
																	.html("")
																	.removeClass(
																			'ui-sgcollapsed sgcollapsed');
														}

													}
												}
											},

											subGridRowExpanded : function(
													subgrid_id, row_id) {
												debugger;
												var subgrid_table_id, pager_id;
												subgrid_table_id = subgrid_id
														+ "_t";
												pager_id = "p_"
														+ subgrid_table_id;
												var rowData = jQuery(
														'#salesRptGrid')
														.jqGrid('getRowData',
																row_id);
												$scope.salesRpt.filterCode = rowData.subGroupCode;
												var Ahurl = '';
												if ($scope.salesRpt.relatedParty == 'N') {
													Ahurl = 'app/salesRpt/getTrialBalanceAHLevel';
												} else {
													if (rowData.relatedParty == 'Y')
														Ahurl = 'app/salesRpt/getTrialBalanceAHLevelRPonly';
													else
														Ahurl = 'app/salesRpt/getTrialBalanceAHLevelExcludeRp';
												}

												$("#" + subgrid_id)
														.html(
																"<table id='"
																		+ subgrid_table_id
																		+ "' class='scroll'></table><div id='"
																		+ pager_id
																		+ "' class='scroll'></div>");
												$http
														.post(Ahurl,
																$scope.salesRpt)
														.success(
																function(data) {
																	if (data.success) {
																		debugger;
																		var tbAHlevelDataList = data.lTrialBalanceAHLevelList;
																		$(
																				"#"
																						+ subgrid_table_id)
																				.jqGrid(
																						{
																							datatype : "local",
																							data : tbAHlevelDataList,
																							colNames : [
																									'Acct Head Code',
																									'Acct Head Name',
																									'Opening Bal',
																									'Debit',
																									'Credit',
																									'Current Bal',
																									'Related Party' ],
																							colModel : [
																									{
																										name : 'acctHeadCode',
																										index : 'acctHeadCode',
																										width : 200,
																										align : "left",
																										searchoptions : {
																											sopt : [ 'cn' ]
																										},
																										classes : 'level_class2'
																									},
																									{
																										name : 'acctHeadName',
																										index : 'acctHeadName',
																										width : 200,
																										align : "left",
																										searchoptions : {
																											sopt : [ 'cn' ]
																										},
																										hidden : false,
																										classes : 'level_class2'
																									},
																									{
																										name : 'openingBalance',
																										index : 'openingBalance',
																										width : 200,
																										align : "right",
																										searchoptions : {
																											sopt : [ 'cn' ]
																										},
																										hidden : false,
																										classes : 'level_class2'
																									},
																									{
																										name : 'debitAmount',
																										index : 'debitAmount',
																										width : 200,
																										align : "right",
																										searchoptions : {
																											sopt : [ 'cn' ]
																										},
																										hidden : false,
																										classes : 'level_class2'
																									},
																									{
																										name : 'creditAmount',
																										index : 'creditAmount',
																										width : 200,
																										align : "right",
																										searchoptions : {
																											sopt : [ 'cn' ]
																										},
																										hidden : false,
																										classes : 'level_class2'
																									},
																									{
																										name : 'currentBalance',
																										index : 'currentBalance',
																										width : 200,
																										align : "right",
																										searchoptions : {
																											sopt : [ 'cn' ]
																										},
																										hidden : false,
																										classes : 'level_class2'
																									},
																									{
																										name : 'relatedParty',
																										index : 'relatedParty',
																										width : 80,
																										align : "right",
																										searchoptions : {
																											sopt : [ 'cn' ]
																										},
																										hidden : true,
																										classes : 'level_class2'
																									}, ],
																							autowidth : true,
																							height : '100%',
																							pager : pager_id,
																							sortname : 'num',
																							sortorder : "asc",
																							// transaction
																							// level
																							subGrid : true,
																							subGridOptions : {
																								"plusicon" : 'ui-icon-plus',
																								"minusicon" : 'ui-icon-minus'
																							},

																							subGridRowExpanded : function(
																									subgrid_child_id,
																									row_id) {
																								debugger;
																								var subgridchild_table_id, pager_id;
																								subgridchild_table_id = subgrid_child_id
																										+ "_t";
																								pager_id = "p_"
																										+ subgridchild_table_id;
																								var ahrowData = jQuery(
																										'#'
																												+ subgrid_table_id)
																										.jqGrid(
																												'getRowData',
																												row_id);
																								$scope.salesRpt.acctHeadCode = ahrowData.acctHeadCode;
																								var transactionURL = '';
																								if ($scope.salesRpt.relatedParty == 'N') {
																									transactionURL = 'app/salesRpt/getTrialBalanceTransactionLevel';
																								} else {
																									if (ahrowData.relatedParty == 'Y')
																										transactionURL = 'app/salesRpt/getTrialBalanceTransactionLevelRPonly';
																									else
																										transactionURL = 'app/salesRpt/getTrialBalanceTransactionLevelExcludeRP';
																								}

																								$(
																										"#"
																												+ subgrid_child_id)
																										.html(
																												"<table id='"
																														+ subgridchild_table_id
																														+ "' class='scroll'></table><div id='"
																														+ pager_id
																														+ "' class='scroll'></div>");
																								$http
																										.post(
																												transactionURL,
																												$scope.salesRpt)
																										.success(
																												function(
																														data) {
																													if (data.success) {
																														debugger;
																														var tbTransactionlevelDataList = data.lTrialBalanceTransactionLevelList;
																														$(
																																"#"
																																		+ subgridchild_table_id)
																																.jqGrid(
																																		{
																																			datatype : "local",
																																			data : tbTransactionlevelDataList,
																																			colNames : [
																																					'Transaction No',
																																					'Ledger Dt',
																																					'Opening Bal',
																																					'Debit',
																																					'Credit',
																																					'Current Bal' ],
																																			colModel : [
																																					{
																																						name : 'transactionNo',
																																						index : 'transactionNo',
																																						width : 200,
																																						align : "left",
																																						searchoptions : {
																																							sopt : [ 'cn' ]
																																						},
																																						classes : 'level_class3'
																																					},
																																					{
																																						name : 'ledgerDate',
																																						index : 'ledgerDate',
																																						width : 200,
																																						align : "left",
																																						searchoptions : {
																																							sopt : [ 'cn' ]
																																						},
																																						hidden : false,
																																						classes : 'level_class3'
																																					},
																																					{
																																						name : 'openingBalance',
																																						index : 'openingBalance',
																																						width : 200,
																																						align : "right",
																																						searchoptions : {
																																							sopt : [ 'cn' ]
																																						},
																																						hidden : false,
																																						classes : 'level_class3'
																																					},
																																					{
																																						name : 'debitAmount',
																																						index : 'debitAmount',
																																						width : 200,
																																						align : "right",
																																						searchoptions : {
																																							sopt : [ 'cn' ]
																																						},
																																						hidden : false,
																																						classes : 'level_class3'
																																					},
																																					{
																																						name : 'creditAmount',
																																						index : 'creditAmount',
																																						width : 200,
																																						align : "right",
																																						searchoptions : {
																																							sopt : [ 'cn' ]
																																						},
																																						hidden : false,
																																						classes : 'level_class3'
																																					},
																																					{
																																						name : 'currentBalance',
																																						index : 'currentBalance',
																																						width : 200,
																																						align : "right",
																																						searchoptions : {
																																							sopt : [ 'cn' ]
																																						},
																																						hidden : false,
																																						classes : 'level_class3'
																																					}, ],
																																			autowidth : true,
																																			height : '100%',
																																			pager : pager_id,
																																			sortname : 'num',
																																			sortorder : "asc",
																																		})
																																.jqGrid(
																																		'setGridParam',
																																		{
																																			data : tbTransactionlevelDataList
																																		})
																																.trigger(
																																		"reloadGrid");
																													}

																												})
																										.error(
																												function(
																														tbAHlevelDataList) {
																												});
																							}
																						})
																				.jqGrid(
																						'setGridParam',
																						{
																							data : tbAHlevelDataList
																						})
																				.trigger(
																						"reloadGrid");
																	}

																})
														.error(
																function(
																		tbAHlevelDataList) {
																});
											}
										}).jqGrid('setGridParam', {
									data : sgListData
								}).trigger("reloadGrid");

					}

				});

app.factory('salesRptService', function($http) {

	return {
		dropDownList : function() {
			return $http.get('app/loadingSummary/dropDownList').then(
					function(result) {
						return result;
					});
		},
		dropDownCustList : function() {
			return $http.get('app/commonUtility/dropDownList').then(
					function(result) {
						return result;
					});
		},
		voyageList : function(vesselCode) {
			var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
			return $http.get(url).then(function(result) {
				return result;
			});
		},
		vessel : function(voyageCode) {
			var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
			return $http.get(url).then(function(result) {
				return result;
			});
		},
		port : function(voyageCode) {
			var url = 'app/salesRpt/voyagePort?voyageCode=' + voyageCode;
			return $http.get(url).then(function(result) {
				return result;
			});
		},

		defaultPort : function() {
			var url = 'app/salesRpt/defaultPortList';
			return $http.get(url).then(function(result) {
				console.log(result);
				return result;
			});
		}
	}

});

