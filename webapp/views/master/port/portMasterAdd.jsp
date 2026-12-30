
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="PortMasterForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6">
         Port Code
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <label for="inputPassword" ng-model="portMaster.portCode" class="control-label-left bold control-label" ng-if="portMaster.isEdit">{{portMaster.portCode}}</label>
         <input type="text" class="form-control input-sm journalVoucher-textBox" ng-model="portMaster.portCode" ng-if="!portMaster.isEdit" name="portCode"
          id="portCode" validation="required" friendly-name="Port Code" typeahead-min-length='1'
          typeahead="r.portCode as r.portCode for r in portList | filter:$viewValue | limitTo:10 | concatPortCode: $viewValue" />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-6 control-label"> Port Type </label>
        <div class="col-md-6">
         <div class="radio radio-inline  p-l-0">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng-model="portMaster.portType" data-ng-change="cleanTer(portMaster.portType)" value="Y">
           <i></i>
           Port
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng-model="portMaster.portType" value="N">
           <i></i>
           Terminal
          </label>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6">Docks</label>
        <div class="col-md-6 inputGroupContainer">
         <selectivity list="docksList" property="portMaster.docksId" id="docksId"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">RTG</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.rtg" maxlength="20" name="rtg" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">RMQC</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.rmqc" maxlength="20" name="rmqc" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">RMGC</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.rmgc" maxlength="20" name="rmgc" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">No.of Cranes</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.noOfCranes" maxlength="20" name="noOfCranes" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Active</label>
        <div class="col-md-6">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" name="portStatus" ng-model="portMaster.portStatus" ng-true-value="'Y'" ng-false-value="'N'">
           <i></i>
          </label>
         </div>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
         Port Name
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="portMaster.portName" maxlength="50" name="portName" validation="required"
          friendly-name="Port Name" typeahead-min-length='1'
          typeahead="r.portName as r.portName for r in portList | filter:$viewValue | limitTo:10 | concatPortName: $viewValue" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6">Berths</label>
        <div class="col-md-6 inputGroupContainer">
         <selectivity list="BerthList" property="portMaster.berthId" id="berthId"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">QGC</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.qgc" maxlength="20" name="qgc" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Refer Points</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.referPoints" maxlength="20" name="referPoints" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Reach Stack</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.reachStack" maxlength="50" name="reachStack" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
         Transhipment Free days
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.transFreeDays" maxlength="10" name="transFreeDays" placeholder="0"
          ng-pattern-restrict="{{numExp}}" form-name="PortMasterForm" validation="required" friendly-name="Transhipment Free days" />
        </div>
       </div>
       

							<div class="form-group">
								<label class="control-label col-md-6 col-lg-6"> STD </label>
								<div class="col-md-2">
									<select id="stdsymb" name="stdsymb"
										ng-model="portMaster.stdsymb" class="custom-select">
										<option value="+">+</option>
										<option value="-">-</option>
									</select>
								</div>
								<div class="col-md-4">
									<selectivity list="allocationList"
										property="portMaster.stdtimezone" id="stdtimezone"
										ng-model="portMaster.stdtimezone" name="stdtimezone"
										form-name="PortMasterForm" 
										friendly-name="STD Time"></selectivity>
								</div>
							</div>
<div class="form-group" ng-show="portMaster.portType == 'Y'">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Terminals</label>
        <div class="col-md-6">
         <ui-select multiple ng-model="portMaster.mulPort" theme="select2" ng-disabled="disabled" name="mulPort" style="width: 218px;"> <ui-select-match
          placeholder="Select...">{{$item.portName}}</ui-select-match> <ui-select-choices repeat="r.portCode as r in portTerminalList | filter: $select.search">{{r.portCode}}</ui-select-choices>
         </ui-select>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">ICD / Rail</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.icd" maxlength="50" name="icd" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Empty Handlers</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm  text-right" ng-model="portMaster.emptyHandlers" maxlength="50" name="emptyHandlers" placeholder="0"
          ng-pattern-restrict="{{numExp}}" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
         Country Name
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6 inputGroupContainer">
         <selectivity list="countryList" property="portMaster.countryId" id="countryId" ng-model="portMaster.countryId" name="countryId"
          form-name="PortMasterForm" validation="required" friendly-name="Country Name"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Website Address</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="portMaster.websiteAddress" maxlength="50" name="websiteAddress" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Port Email</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="portMaster.portEmail" maxlength="50" name="portEmail" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
         Port ISO Code
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="portMaster.portIsoCode" maxlength="20" name="portIsoCode" validation="required"
          friendly-name="Port ISO Code " id="portIsoCode" valid-method="submit" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
         Port ISO Name
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="portMaster.portIsoName" name="portIsoName" 
          friendly-name="Port ISO Name " id="portIsoName" valid-method="submit" />
        </div>
       </div>
       <div class="form-group">
						<label class="control-label col-md-6 col-lg-6"> DST </label>
						<div class="col-md-2">
							<select id="dstsymb" name="dstsymb" ng-model="portMaster.dstsymb"
								class="custom-select">
								<option value="+">+</option>
								<option value="-">-</option>
							</select>
						</div>
						<div class="col-md-4">
							<selectivity list="allocationList"
								property="portMaster.dstimezone" id="dstimezone"
								ng-model="portMaster.dstimezone" name="dstimezone"
								form-name="PortMasterForm" 
								friendly-name="DST Time"></selectivity>
						</div>

					</div>
        </fieldset>
       </div>
					
					
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" type="button" class="btn btn-success" ng-if="!portMaster.isEdit" ng-click="save(PortMasterForm,portMaster)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" type="button" class="btn btn-success" ng-if="portMaster.isEdit" ng-click="update(PortMasterForm,portMaster)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button" ng-if="!portMaster.isEdit" ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <button class="btn btn-info" type="button" ng-if="portMaster.isEdit" ng-click="reset1()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <button class="btn btn-danger" type="reset" class="btn btn-success" ng-if="!portMaster.isEdit" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
       <button class="btn btn-danger" type="reset" class="btn btn-success" ng-if="portMaster.isEdit" ng-click="cancel1()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>