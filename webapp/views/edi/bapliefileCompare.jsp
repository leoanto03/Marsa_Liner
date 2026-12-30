<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
    
    
    <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
     
       <div class="form-group">
        <label class="col-md-5 control-label">Port</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" Search " ng-model="portCode"
          typeahead="c as c.portCode for c in port | filter:$viewValue | limitTo:10">
        </div>
       </div>
       
        <div class="form-group">
        <label class="col-md-5 control-label">Vessel</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm text-muted" 
               ng-model="vessel" readonly >
    </div>
       </div>
       
        <div class="form-group">
        <label class="col-md-5 control-label">Voyage </label>
        <div class="col-md-7">
          <input type="text" class="form-control input-sm text-muted" 
               ng-model="voyage" readonly >
        </div>
       </div>
       
  <!--       <div class="form-group">
        <label class="col-md-5 control-label">Sailing Date</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm text-muted" 
               ng-model="sDate" readonly >
        </div>
       </div> -->
       
      </fieldset>
     </div>
     
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
     
       <div class="form-group">
        <label class="col-md-5 control-label">Baplie File</label>
        <div class="col-md-7">
         <input type="file" class="form-control btn-primary" name="bapliefile"
          onchange="angular.element(this).scope().uploadFile(this)" accept=".xlsx,.xls" />
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-5 control-label">DPA/Slot Message File</label>
        <div class="col-md-7">
         <input type="file" class="form-control btn-primary" name="dpafile"
          onchange="angular.element(this).scope().uploaddpsFile(this)" accept=".xlsx,.xls" />
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="text-center">
     <div class="row ">
      <div class="col-md-12 ">
      
       <button class="btn btn-success" type="button" ng-click="uploadFileUpload()" tooltip="Import">
        COMPARE
       </button>
         <button class="btn btn-success" type="button" ng-click="uploadSlotMessage()" tooltip="Import"   ng-disabled="!isAllMatched()">
        Upload Slot Message
       </button>
       
       
			<button class="btn btn-info"
			        type="button"
			        ng-click="loadingSummaryFlow()">
			    <i class="fa"></i> Add & Approve
			</button>

      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div> 

      <div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>

<div class="wrapper-md">

<div class="panel panel-default panel-default-list" st-table="displayedMissingCont" st-safe-src="missingCombinedList">
    <%@include file="/views/layout/panel-header.jsp"%>
    <div class="panel-body float-left padding-0">

        <div class="table-responsive">
            <table class="table table-striped table-hover dataTable no-footer">
                <thead class="dataTables-Main-Head">
                    <tr>
                        <th class="text-center">CONTAINER</th>
					    <th class="text-center">STOWAGE</th>
					
					    <!-- LOCATION -->
					    <th class="text-center">POL</th>
					    <th class="text-center">POD</th>
					    <th class="text-center">FPOD</th>
					    <th class="text-center">POL SEQ</th>
					
					    <!-- CONTAINER DETAILS -->
					    <th class="text-center">SIZE</th>
					    <th class="text-center">TYPE</th>
					    <th class="text-center">CLASS</th>
					    <th class="text-center">TEMP</th>
					    <th class="text-center">WEIGHT</th>
					    <th class="text-center">VGM</th>
					    <th class="text-center">WEIGHT METHOD</th>
					
					    <th class="text-center">MLO</th>
					    <th class="text-center">SLOT AC</th>
					    <th class="text-center">SUB SLOT</th>
					    <th class="text-center">STACK</th>
					    <th class="text-center">SLOT LOSS</th>
					    <th class="text-center">REMARKS</th>
					    <th class="text-center">SIGN PARTY</th>
					    <th class="text-center">REF NO</th>
					    <th class="text-center">SHIP TERM</th>
					
					    <th class="text-center">UN NO</th>
                        <th st-sort="getStatus" class="sorting width_4 text-center">STATUS</th>
                        <th class="sorting width_4 text-center">ACTION</th>
                    </tr>
                </thead>
                <tbody class="dataTables-Main-Body">
                    <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="cont in displayedMissingCont">

						    <td class="text-center">{{cont.containerId}}</td>
						    <td class="text-center">{{cont.stowage}}</td>
						
						    <td class="text-center">{{cont.pol}}</td>
						    <td class="text-center">{{cont.pod}}</td>
						    <td class="text-center">{{cont.fpod}}</td>
						    <td class="text-center">{{cont.polSeqNo}}</td>
						
						    <td class="text-center">{{cont.slotsize}}</td>
						    <td class="text-center">{{cont.type}}</td>
						    <td class="text-center">{{cont.classNo}}</td>
						    <td class="text-center">{{cont.temp}}</td>
						    <td class="text-center">{{cont.weight}}</td>
						    <td class="text-center">{{cont.vgm}}</td>
						    <td class="text-center">{{cont.weightMethod}}</td>
						
						    <td class="text-center">{{cont.mlo}}</td>
						    <td class="text-center">{{cont.slotAc}}</td>
						    <td class="text-center">{{cont.subSlot}}</td>
						    <td class="text-center">{{cont.stack}}</td>
						    <td class="text-center">{{cont.slotLoss}}</td>
						    <td class="text-center">{{cont.remarks}}</td>
						    <td class="text-center">{{cont.signingParty}}</td>
						    <td class="text-center">{{cont.refNo}}</td>
						    <td class="text-center">{{cont.shipmentTerm}}</td>
						
    						<td class="text-center">{{cont.unNo}}</td>
                        <td class="text-center" ng-style="{
                        'color': cont.duplicate ? '#dc3545' : (cont.missingInBaplie || cont.missingInDpa ? '#fd7e14' : '#198754'),
                        'font-weight': 'bold' }">
                            {{ cont.duplicate ? 'DUPLICATE' : cont.missingInDpa ? 'MISSING IN DPA ': cont.missingInBaplie  ? 'MISSING IN BAPLIE ' : 'MATCH' }}
                        </td>
                        
                        <td class="text-center">
                    <button class="btn btn-xs btn-primary" ng-if="cont.duplicate" ng-click="mergeToDpa(cont)">
                        <i class="fa fa-compress"></i> Merge
                    </button>

                    <button class="btn btn-xs btn-danger" ng-if="cont.missingInBaplie" ng-click="deleteFromDpa(cont)">
                        <i class="fa fa-trash"></i> Delete
                    </button>

                    <span class="btn btn-xs btn-success" ng-if="cont.missingInDpa" class="text-muted">
                       <i class="fa fa-exclamation-triangle"></i> 
                    </span>
                    
                    <span ng-if="!cont.duplicate && !cont.missingInBaplie && !cont.missingInDpa" class="text-muted">
                        <i class="fa fa-check"></i>
                    </span>
                </td>
                        
                    </tr>
                </tbody>
            </table>
            <footer class="panel-footer">
                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
            </footer>
        </div>
    </div>
</div>

</div>		 