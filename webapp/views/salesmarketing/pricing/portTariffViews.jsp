
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a> Finance </a>
    </li>
    <li>
     <a>Control Screen</a>
    </li>
     <li>
     <a>Tariff</a>
    </li>
    <li>
     <a>Port Tariff</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Port</label>
        <div class="col-md-7">
         <input type="text" ng-model="porttariff.port" placeholder=" Port " typeahead="c as c.portCode for c in port | filter:$viewValue| limitTo:10"
          typeahead-on-select='onSelectPort($item, $model, $label)' "  class="form-control input-sm" ng-disabled="true" />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid From </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control input-sm" name="validFrom" id="validFrom" ng-model="porttariff.validFrom" />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         <!-- <input type="date" class="form-control input-sm" name="validFrom" data-ng-model="porttariff.validFrom" required> -->
        </div>
       </div>
              <div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="porttariff.validTo" />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         <!-- <input type="date" class="form-control input-sm" name="validFrom" data-ng-model="porttariff.validFrom" required> -->
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Calculate Service Tax</label>
        <div class="col-md-7 ">
         <select ng-model="porttariff.serviceTax" class="form-control input-sm">
          <option value="Y">Y</option>
          <option value="N">N</option>
         </select>
        </div>
       </div>
       
        
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Port Charge Type</label>
        <div class="col-md-7">
         <div class="input-group">
          <input type="text" ng-model="porttariff.chargeType" placeholder=" Charge Type " typeahead="c as c.chargesname for c in chargeType | filter:startsWith($viewValue)| limitTo:10"
           typeahead-on-select='onSelectchargetype($item, $model, $label)' "  class="form-control input-sm" ng-disabled="true" />
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="addChargeType()" ng-disabled="true">
            <i class="fa fa-plus"></i>
           </button>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Display Order</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" 0.0 " ng-model="porttariff.displayOrder">
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-5 control-label">Rebate </label>
        <div class="col-md-7 ">
         <select ng-model="porttariff.rebate" class="form-control input-sm">
          <option value="Y">Y</option>
          <option value="N">N</option>
         </select>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Currency</label>
        <div class="col-md-6 inputGroupContainer">
         <input type="text" ng-model="porttariff.currency" placeholder=" Currency " typeahead="c as c.currency for c in  currency | filter:$viewValue| limitTo:10"
          typeahead-on-select='onSelectcurrency($item, $model, $label)' class="form-control input-sm" />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Calculation Type</label>
        <div class="col-md-6 inputGroupContainer">
         <button ng-click="calcutetype = 'slab'" class="btn m-b-xs btn-sm btn-info btn-addon">Slab</button>
         <button ng-click="calcutetype = 'flat'" class="btn m-b-xs btn-sm btn-info btn-addon">FLAT</button>
         <button ng-click="calcutetype = 'increamental'" class="btn m-b-xs btn-sm btn-info btn-addon">Incremental</button>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row book-widget-row">
     <fieldset>
      <div class="form-group" ng-show="calcutetype == 'slab'">
       <label class="col-md-5 control-label">
        <span style="color: red">*If slab is unavailable click Flat</span>
       </label>
      </div>
      <div class="form-group" ng-show="calcutetype == 'increamental'">
       <label class="col-md-5 control-label">
        <span style="color: red">
         *Use this option when slab rate is increamental.
         <br>
         Ex:For GRT (0-30000)- 0.799,(30001-60000)- 0.6975
         <br>
         If GRT is 34000 then (30000*0.799)+(34000-30000)*0.6975
        </span>
       </label>
      </div>
      <div ng-show="calcutetype == 'flat'">
       <div class="col-sm-12 col-md-12 col-lg-12 col-md-offset-1 padding-bottom-10">
        <div id="handsonflat" class="handsontable" style="width: 100%; height: 100px; overflow: inherit;"></div>
       </div>
      </div>
      <div ng-show="calcutetype == 'slab'">
       <div class="col-sm-12 col-md-12 col-lg-12 col-md-offset-1 padding-bottom-10">
        <div id="handsonslab" class="handsontable" style="width: 100%; height: auto; overflow: inherit;"></div>
       </div>
      </div>
      <br>
      <br>
      <div ng-show="calcutetype == 'increamental'">
       <div class="col-sm-12 col-md-12 col-lg-12 col-md-offset-1 padding-bottom-10">
        <div id="handsonIncreamentslab" class="handsontable" style="width: 100%; height: auto; overflow: inherit;"></div>
       </div>
      </div>
     </fieldset>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
      <!--  <button class="btn btn-success ng-scope" type="button" ng-if="!edit" ng-click="onSubmit(porttariff)">
        <i class="fa fa-save"></i>
        Save
       </button> -->
       <!-- <button class="btn btn-success ng-scope" type="button" ng-if="edit" ng-click="onUpdate(porttariff)">
        <i class="fa fa-save"></i>
        Update
       </button> -->
		<!-- <button class="btn btn-primary ng-scope" type="button" ng-if="edit" ng-click="saveAsNew(porttariff)">
		 <i class="fa fa-save"></i>
		 Save as New
		</button> -->
       <button class="btn btn-danger" ng-click="cancel()" type="button">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      <!--  <button class="btn btn-success ng-scope" type="button" ng-if="edit" ng-click="addPortTariff()">
        <i class="fa fa-plus"></i>
        Add
       </button> -->
      </div>
     </div>
    </div>
   </form>
  </div>
  <div class="panel-body">
   <div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
     <div class="panel-heading panel-heading-form font-bold">
      <ol class="breadcrumb padding-left-0">
       <li>
        <a>Port Tariff</a>
       </li>
      </ol>
     </div>
     <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
      <div class="widget-body no-padding ">
       <div class="table-responsive ">
        <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <thead class="dataTables-Main-Head">
          <tr>
           <th class="width_12" st-sort="port">Port</th>
           <th class="width_12" st-sort="validFrom">Valid From</th>
           <th class="width_12" st-sort="validTo">Valid To</th>
           <th class="width_12" st-sort="chargeType">Charge Type</th>
           <th class="width_12" st-sort="currency">Currency</th>
           <th class="width_12">Action</th>
          </tr>
         </thead>
         <tbody ng-repeat="objPorttariffItem in displayedCollection ">
          <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
           <td class="width_12">
            <span tooltip="{{objPorttariffItem.port}}" class="tool-tip-span"> {{objPorttariffItem.port}}</span>
           </td>
           <td class="width_12">
            <span tooltip="{{objPorttariffItem.validFrom}}" class="tool-tip-span"> {{objPorttariffItem.validFrom}}</span>
           </td>
           <td class="width_12">
            <span tooltip="{{objPorttariffItem.validTo}}" class="tool-tip-span"> {{objPorttariffItem.validTo}}</span>
           </td>
           <td class="width_12">
            <span tooltip="{{objPorttariffItem.chargeType}}" class="tool-tip-span">{{objPorttariffItem.chargeType}}</span>
           </td>
           <td class="width_12">
            <span tooltip="{{objPorttariffItem.currency}}" class="tool-tip-span">{{objPorttariffItem.currency}}</span>
           </td>
           <td class="td-actions text-center">
           <%-- <security:authorize access="hasRole('${form_code}_${modify}')">
            <span>
             <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objPorttariffItem.id)" tooltip="Edit"></i>
            </span>
            </security:authorize> --%>
            <span></span>
            <%-- <security:authorize access="hasRole('${form_code}_${delete}')">
            <span>
             <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objPorttariffItem.id,$index)" tooltip="Delete"></i>
            </span>
            </security:authorize> --%>
           </td>
          </tr>
         </tbody>
        </table>
       </div>
       <footer class="panel-footer">
        <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
       </footer>
      </div>
     </div>
    </div>
    </article>
   </div>
   </section>
  </div>
 </div>
 <!-- 
         -->
 <script type="text/ng-template" id="myModalContent.html">
 <div class="modal-header">
                <button type="button" class="close" 
                   data-dismiss="modal">
                       <span aria-hidden="true">&times;</span>
                       <span class="sr-only">Close</span>
                </button>
                <h4 class="modal-title" id="myModalLabel">
                    
Charge Types 
                </h4>
            </div>
            
             
            <div class="modal-body">
               <alert  ng-show="exist==true">
 Charge Already exists
</alert>
                <form class="form-horizontal" role="form">
                  <div class="form-group">
                    <label  class="col-sm-2 control-label"
                              for="inputEmail3">Charge Type Name</label>
                    <div class="col-sm-10">
 
                                 <input type="text" class="form-control" 
                                 name="chargetype" data-ng-model="input.chargetypenew"  ng-blur="checkChargeType()"required   ng-focus="true">
                    </div>
                  </div>
                   <div class="form-group">
                    <label class="col-sm-2 control-label"
                          for="inputPassword3" >Remarks</label>
                    <div class="col-sm-10">
                   <input type="text" class="form-control" 
                                 name="remarks" data-ng-model="input.remarks" required>
                    </div>
                  </div>
                  <div class="form-group">
                    <div class="col-sm-offset-2 col-sm-10">
                      <div class="checkbox">
                        <label>
                            <input type="checkbox" checked data-ng-model="input.active"/> Active
                        </label>
                      </div>
                    </div>
                   
                  </div>
                 
                </form>
                
                
                
                
                
                
            </div>
            
         
            <div class="modal-footer">
                  <button class="btn btn-primary" ng-click="ok()">OK</button>
            <button class="btn btn-warning" ng-click="cancel()">Cancel</button>
            </div>
        </div>


    </script>
    
    
    
