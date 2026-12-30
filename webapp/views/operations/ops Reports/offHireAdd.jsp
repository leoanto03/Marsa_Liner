<style>
.equi-align {
	margin: 0 !important;
	line-height: 30px !important;
}

.textareath {
	resize: vertical;
	max-height: 124px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="OffHireForm">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Vessel Name <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="vesselList"
										property="OffHireDate.vesselCode" id="vesselName"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Service </label>
								<div class="col-md-5">
									<label class="form-control input-sm">{{OffHireDate.service}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="control-label col-md-4">Steaming From </label>
								<div class="col-md-5">
									<!--  <input type="text" class="form-control input-sm" ng-model="OffHireDate.fromPort" name="streamFrom" id="streamFrom"
		        typeahead="streamFrom.speed as streamFrom.text for streamFrom in streamFromList | filter:$viewValue" 
		        typeahead-editable="false" ng-blur="clearUnselected('fromPort','streamFrom')"
		        typeahead-on-select='setSelected($item,"fromPortSeq")'/> -->
									<selectivity list="streamFromList"
										property="OffHireDate.fromPort" id="streamFrom"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Off Hire From </label>
								<div class="col-md-5">
									<!-- <bootstrapdatetimepicker  property="OffHireDate.offHireFrom" id="offHireFrom"></bootstrapdatetimepicker>  -->
									<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm"
										ng-model="OffHireDate.offHireFrom"
										property="OffHireDate.offHireFrom" id="offHireFrom"
										ng-blur="loadTime(this.id)" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Total Off Hire </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="totalOffHire" ng-model="OffHireDate.totalOffHire"
										id="totalOffHire">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> DLOSP Time </label>
								<div class="col-md-5">
									<!-- <bootstrapdatetimepicker  property="OffHireDate.dlsopTime" id="dlsopTime"></bootstrapdatetimepicker>  -->
									<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm"
										ng-model="OffHireDate.dlsopTime"
										property="OffHireDate.dlsopTime" id="dlsopTime"
										ng-blur="loadTime(this.id)" />
									<!--        <input type="text" class="form-control input-sm" name="dlsopTime"  ng-model="OffHireDate.dlsopTime"  id="dlsopTime"  > -->
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">ROB@ DLOSB - GO
									(MT) </label>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="dlsopGo"
										ng-model="OffHireDate.dlsopGo" id="dlsopGo">
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label">ROB@ DLOSB -
									FO(MT) </label>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="dlsopFo"
										ng-model="OffHireDate.dlsopFo" id="dlsopFo">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Misc. cost </label>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="miscCost" ng-model="OffHireDate.miscCost" id="miscCost">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Speed Up Bunker
									Claim</label>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="bunkerClaim" ng-model="OffHireDate.bunkerClaim"
										id="bunkerClaimCost">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">MGO  / VLSFO ADDL. Consumption Claim</label>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="bunkerMgoVlsfoClaim" ng-model="OffHireDate.bunkerMgoVlsfoClaim"
										id="bunkerMgoVlsfoClaimCost">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Vessel Returned
									To Owner/Service Change </label>
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="OffHireDate.vesselreturned" value="Y"> <i></i>
											YES
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="OffHireDate.vesselreturned" value="N"> <i></i>
											NO
										</label>
									</div>
								</div>
							</div>
							
							
							
							
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Stopped in between Voyage</label>
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="OffHireDate.voyagereturned" value="Y"> <i></i>
											YES
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="OffHireDate.voyagereturned" value="N"> <i></i>
											NO
										</label>
									</div>
								</div>
							</div>
							
							
							
							
							
							

						</fieldset>
					</div>


					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Voyage <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="voyageList" property="OffHireDate.voyageId"
										id="voyageName" object="selectedVoyage"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Port of Call </label>
								<div class="col-md-5">

									<selectivity list="portOffList" property="OffHireDate.portId"
										id="portOfCall"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Steaming To</label>
								<div class="col-md-5">
									<!--  <input type="text" class="form-control input-sm" id="streamTo" ng-model="OffHireDate.toPort" name="streamTo"
        typeahead="streamTo.speed as streamTo.text for streamTo in streamToList | filter:$viewValue" 
        typeahead-editable="false" /> -->
									<selectivity list="streamToList" property="OffHireDate.toPort"
										id="streamTo"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Off Hire To </label>
								<div class="col-md-5">
									<!-- <bootstrapdatetimepicker  property="OffHireDate.offHireTo" id="offHireTo"></bootstrapdatetimepicker> -->
									<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm"
										ng-model="OffHireDate.offHireTo"
										property="OffHireDate.offHireTo" id="offHireTo"
										ng-blur="loadTime(this.id)" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Reasons for Off
									Hire </label>
								<div class="col-md-5">
									<textarea ng-model="OffHireDate.reasonOffHire"
										id="reasonOffHire" name="reasonOffHire"
										class="custom-scroll width_100 textareath" rows="5"></textarea>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Upload OffHire
									Survey </label>
								<div class="col-md-8">
									<div class="input-group">
										<div id="image-holder"></div>
										<input type="file" class="form-control" name="uploadPhoto"
											ng-model="OffHireDate.uploadPhoto" id="uploadPhoto"
											onchange="angular.element(this).scope().uploadFile(this)"
											accept=".docx,.xls,.png,.jpg,.pdf" /> <br>
									</div>

									<a id="fileExport" class="link" ng-if="OffHireDate.edit"
										href="{{OffHireDate.uploadPhoto}}">
										<button class="col-md-4" ng-click="fileDownload()">Extract</button>
									</a>
									<button class="link"
										ng-click="uploadOffhire(OffHireDate.uploadPhoto)">Upload</button>
									<div class="input-group" ng-if="OffHireDate.edit">
										<label class="col-md-3 nopadding equi-align">{{OffHireDate.uploadPhoto}}</label>
									</div>
									<br>
									<!--  style = "margin-top: -81px;margin-left: 245px;" -->
									<!--  ng-if="!OffHireDate.edit" -->

								</div>
							</div>
							<div class="form-group">
					<div class="row book-widget-row">
								<label class="col-md-4 control-label">Upload OffHire Files</label>
								<div class="col-md-6">
								<div class="input-group">
								 <input type="file" class="form-control btn-primary" name="Upload file"
								  onchange="angular.element(this).scope().uploadFile(this)" accept=".docx,.xls,.png,.jpg,.pdf"/>
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
					</div>
							<div class="form-group">
					<div class="row book-widget-row">					
					<label class="col-md-4 control-label"></label>
					<div class="col-md-6">
						<div class="" ng-repeat="(tIndex, filelist) in OffHireDate.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.offHireId!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.offHireId==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
							</div>
					</div>
						</fieldset>
					</div>
				</div>
				<div class="row">
					<div class="col-sm-24 col-md-10 col-lg-8">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"> </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">FO Qty</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">FO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">GO Qty</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">GO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>
								
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Bunkers (Upon
									offhire ) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">FO Qty</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromFo"
												ng-model="OffHireDate.bunkerOffHireFromFo"
												id="bunkerOffHireFromFo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">FO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromFoRate"
												ng-model="OffHireDate.bunkerOffHireFromFoRate"
												id="bunkerOffHireFromFoRate">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">GO Qty</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromDo"
												ng-model="OffHireDate.bunkerOffHireFromDo"
												id="bunkerOffHireFromDo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">GO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromDoRate"
												ng-model="OffHireDate.bunkerOffHireFromDoRate"
												id="bunkerOffHireFromDoRate">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Bunkers recd
									(Upon offhire ) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">FO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromFo"
												ng-model="OffHireDate.bunkerRecordFromFo"
												id="bunkerRecordFromFo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- 	<label class="col-md-6 nopadding equi-align">FO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromFoRate"
												ng-model="OffHireDate.bunkerRecordFromFoRate"
												id="bunkerRecordFromFoRate">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">GO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromDo"
												ng-model="OffHireDate.bunkerRecordFromDo"
												id="bunkerRecordFromDo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">GO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromDoRate"
												ng-model="OffHireDate.bunkerRecordFromDoRate"
												id="bunkerRecordFromDoRate">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group" >
								<label class="col-md-4 control-label"> Bunkers (Upon
									onhire) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">FO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromFo" 
												ng-model="OffHireDate.bunkerOnHireFromFo"
												id="bunkerOnHireFromFo" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<!-- 	<label class="col-md-6 nopadding equi-align">FO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromFoRate"
												ng-model="OffHireDate.bunkerOnHireFromFoRate"
												id="bunkerOnHireFromFoRate" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">GO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromDo"
												ng-model="OffHireDate.bunkerOnHireFromDo"
												id="bunkerOnHireFromDo" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">GO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromDoRate"
												ng-model="OffHireDate.bunkerOnHireFromDoRate"
												id="bunkerOnHireFromDoRate" ng-disabled="hideonHire">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Total Bunker
									Consumption </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">FO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerFo" ng-model="OffHireDate.totalBunkerFo"
												id="totalBunkerFo">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align"></label>
										<div class="col-md-6 nopadding">
											<!-- <input type="text" class="form-control input-sm"
												name="totalBunkerFoRate" ng-model="OffHireDate.totalBunkerFoRate"
												id="totalBunkerFoRate"> -->
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<!-- 	<label class="col-md-6 nopadding equi-align">GO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerDo" ng-model="OffHireDate.totalBunkerDo"
												id="totalBunkerDo">
										</div>
									</div>

									<!-- <div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">GO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerDoRate" ng-model="OffHireDate.totalBunkerDoRate"
												id="totalBunkerDoRate">
										</div>
									</div> -->
								</div>
							</div>
						</fieldset>
					</div>

				</div>
				
				
				
	
				
			<!-- 	
				<div class="row">
					<div class="col-sm-24 col-md-10 col-lg-8">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"> </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSFO Qty</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSFO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">HSFO Qty</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">HSFO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>
									
								</div>
							</div>
							

							<div class="form-group">
								<label class="col-md-4 control-label"> Bunkers (Upon
									offhire ) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSFO Qty</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromLsfo"
												ng-model="OffHireDate.bunkerOffHireFromLsfo"
												id="bunkerOffHireFromLsfo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSFO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromLsfoRate"
												ng-model="OffHireDate.bunkerOffHireFromLsfoRate"
												id="bunkerOffHireFromLsfoRate">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">HSFO Qty</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromHsfo"
												ng-model="OffHireDate.bunkerOffHireFromHsfo"
												id="bunkerOffHireFromHsfo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">HSFO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromHsfoRate"
												ng-model="OffHireDate.bunkerOffHireFromHsfoRate"
												id="bunkerOffHireFromHsfoRate">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Bunkers recd
									(Upon offhire ) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSFO</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromLsfo"
												ng-model="OffHireDate.bunkerRecordFromLsfo"
												id="bunkerRecordFromLsfo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
											<label class="col-md-6 nopadding equi-align">LSFO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromLsfoRate"
												ng-model="OffHireDate.bunkerRecordFromLsfoRate"
												id="bunkerRecordFromLsfoRate">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">HSFO</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromHsfo"
												ng-model="OffHireDate.bunkerRecordFromHsfo"
												id="bunkerRecordFromHsfo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">HSFO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromHsfoRate"
												ng-model="OffHireDate.bunkerRecordFromHsfoRate"
												id="bunkerRecordFromHsfoRate">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group" >
								<label class="col-md-4 control-label"> Bunkers (Upon
									onhire) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSFO</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromLsfo" 
												ng-model="OffHireDate.bunkerOnHireFromLsfo"
												id="bunkerOnHireFromLsfo" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
											<label class="col-md-6 nopadding equi-align">LSFO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromLsfoRate"
												ng-model="OffHireDate.bunkerOnHireFromLsfoRate"
												id="bunkerOnHireFromLsfoRate" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">HSFO</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromHsfo"
												ng-model="OffHireDate.bunkerOnHireFromHsfo"
												id="bunkerOnHireFromHsfo" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">HSFO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromHSFORate"
												ng-model="OffHireDate.bunkerOnHireFromHsfoRate"
												id="bunkerOnHireFromHsfoRate" ng-disabled="hideonHire">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Total Bunker
									Consumption </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSFO</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerLsfo" ng-model="OffHireDate.totalBunkerLsfo"
												id="totalBunkerLsfo">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align"></label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerFoRate" ng-model="OffHireDate.totalBunkerFoRate"
												id="totalBunkerFoRate">
										</div>
									</div>
									<div class="col-md-3 nopadding">
											<label class="col-md-6 nopadding equi-align">HSFO</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerHsfo" ng-model="OffHireDate.totalBunkerHsfo"
												id="totalBunkerHsfo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">GO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerDoRate" ng-model="OffHireDate.totalBunkerDoRate"
												id="totalBunkerDoRate">
										</div>
									</div>
								</div>
							</div>
						</fieldset>
					</div>

				</div> -->
				<div class="row">
					<div class="col-sm-24 col-md-10 col-lg-8">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"> </label>
								<div class="col-md-8">
								
								<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSMGO QTY</label>
										<div class="col-md-6 nopadding"></div>
									</div>
									
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSMGO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>
									
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">VLSFO Qty</label>
										<div class="col-md-6 nopadding"></div>
									</div>
									
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">VLSFO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Bunkers (Upon
									offhire ) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">LSMGO Qty</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromLsmgo"
												ng-model="OffHireDate.bunkerOffHireFromLsmgo"
												id="bunkerOffHireFromLsmgo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">LSMGO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromLsmgoRate"
												ng-model="OffHireDate.bunkerOffHireFromLsmgoRate"
												id="bunkerOffHireFromlsmgoRate">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">VLSFO Qty</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromVlsfo"
												ng-model="OffHireDate.bunkerOffHireFromVlsfo"
												id="bunkerOffHireFromVlsfo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">VLSFO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromVlsfoRate"
												ng-model="OffHireDate.bunkerOffHireFromVlsfoRate"
												id="bunkerOffHireFromVlsfoRate">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Bunkers recd
									(Upon offhire ) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">LSMGO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromLsmgo"
												ng-model="OffHireDate.bunkerRecordFromLsmgo"
												id="bunkerRecordFromLsmgo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- 	<label class="col-md-6 nopadding equi-align">LSMGO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromLsmgoRate"
												ng-model="OffHireDate.bunkerRecordFromLsmgoRate"
												id="bunkerRecordFromLsmgoRate">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">VLSFO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromVlsfo"
												ng-model="OffHireDate.bunkerRecordFromVlsfo"
												id="bunkerRecordFromVlsfo">
										</div>
									</div>

									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">VLSFO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerRecordFromVlsfoRate"
												ng-model="OffHireDate.bunkerRecordFromVlsfoRate"
												id="bunkerRecordFromVlsfoRate">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group" >
								<label class="col-md-4 control-label"> Bunkers (Upon
									onhire) </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">LSMGO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromLsmgo" 
												ng-model="OffHireDate.bunkerOnHireFromLsmgo"
												id="bunkerOnHireFromLsmgo" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<!-- 	<label class="col-md-6 nopadding equi-align">LSMGO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromLsmgoRate"
												ng-model="OffHireDate.bunkerOnHireFromLsmgoRate"
												id="bunkerOnHireFromLsmgoRate" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">VLSFO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromVlsfo"
												ng-model="OffHireDate.bunkerOnHireFromVlsfo"
												id="bunkerOnHireFromVlsfo" ng-disabled="hideonHire">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">VLSFO Rate</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOnHireFromVlsfoRate"
												ng-model="OffHireDate.bunkerOnHireFromVlsfoRate"
												id="bunkerOnHireFromVlsfoRate" ng-disabled="hideonHire">
										</div>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Total Bunker
									Consumption </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<!-- <label class="col-md-6 nopadding equi-align">LSMGO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerLSMGO" ng-model="OffHireDate.totalBunkerLsmgo"
												id="totalBunkerLsmgo">
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align"></label>
										<div class="col-md-6 nopadding">
											<!-- <input type="text" class="form-control input-sm"
												name="totalBunkerFoRate" ng-model="OffHireDate.totalBunkerFoRate"
												id="totalBunkerFoRate"> -->
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<!-- 	<label class="col-md-6 nopadding equi-align">VLSFO</label> -->
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerVLSFO" ng-model="OffHireDate.totalBunkerVlsfo"
												id="totalBunkerVlsfo">
										</div>
									</div>

									<!-- <div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">GO Rate</label>
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="totalBunkerDoRate" ng-model="OffHireDate.totalBunkerDoRate"
												id="totalBunkerDoRate">
										</div>
									</div> -->
								</div>
							</div>
						</fieldset>
					</div>

				</div>
				
				

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!OffHireDate.edit"
								ng-click="submit(OffHireForm);">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="OffHireDate.edit"
								ng-click="submit(OffHireForm);">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>

	</div>
</div>