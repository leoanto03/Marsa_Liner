<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="serviceallocationform">
    <header></header>
    <fieldset>
     <div class="form-group col-xs-12 " id="inputField">
      <label for="inputPassword" class="col-xs-4">Service<span style="color: red;">*</span></label>
      <div class="col-md-4">
      
       <selectivity list="serviceList" property="serviceallocation.service" id="sector" ng-model="serviceallocation.service" name="service" 
          form-name="serviceallocationform" validation="required" friendly-name="Service Name"></selectivity>
      
       <!-- <select class="form-control" name="service" ng-model="serviceallocation.service"
        ng-options="r.sectorCode as r.sectorName for r in serviceList" required="true">
        <option value="" selected="selected">--Select--</option>
       </select> -->
      </div>
     </div>
     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
       <div class="content well">
        <div ng-repeat="(tIndex, table) in serviceallocation.tables">
         <div class="row padding-top-15">
          <div class="col-md-12">
           <table class="table table-bordered">
            <tr>
             <th>Select</th>
             <th>Vessel<span style="color: red;">*</span></th>
             <th>VAO<span style="color: red;">*</span></th>
             <th>Capacity<span style="color: red;">*</span></th>
             <th>Tonnage<span style="color: red;">*</span></th>
             <th>Add/Remove Slot</th>
            </tr>
            <tbody ng-repeat="(trIndex, row) in table.row">
             <tr>
              <!-- <td>
               <input type="checkbox" ng-model="row.section" id="section">
              </td> -->
               <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.section[$index]"><i></i></label></td>
              <td>
               <selectivity list="vesselList" property="row.vessel" name="{{ 'vessel' + trIndex }}" ng-model="row.vessel" id="vessel{{trIndex+1}}" 
         	 form-name="serviceallocationform" validation="required" friendly-name="{{ 'Row' + (trIndex+1) + '(Vessel Name)'}}"></selectivity>
              
               <!-- <select class="form-control" name="vessel" ng-model="row.vessel"
                ng-options="r.vesselId as r.vesselName for r in vesselList" required="true">
                <option value="" selected="selected">--Select--</option>
               </select> -->
               
              </td>
              <td>
              
              <selectivity list="vaoList" property="row.vao" id="vao{{trIndex+1}}" ng-model="row.vao" name="{{ 'vao' + trIndex }}"
         	 form-name="serviceallocationform" validation="required" friendly-name="{{ 'Row' + (trIndex+1) + '(Vao)'}}"></selectivity>
         	 
             <!--   <select class="form-control" name="vao" ng-model="row.vao" ng-options="r.mloCode as r.mloName for r in vaoList"
                required="true">
                <option value="" selected="selected">--Select--</option>
               </select> -->
              </td>
              <td>
               <input type="text" class="form-control text-right" name="{{ 'cpty' + trIndex }}" id="cpty{{trIndex+1}}" ng-model="row.cpty" property="row.cpty" form-name="serviceallocationform" validation="required|numeric" friendly-name="{{ 'Row' + (trIndex+1) + '(Capacity)'}}"  />
              </td>
              <td>
               <input type="text" class="form-control text-right" name="{{ 'ton' + trIndex }}" id="ton{{trIndex+1}}" ng-model="row.ton" property="row.ton" form-name="serviceallocationform" validation="required|numeric" friendly-name="{{ 'Row' + (trIndex+1) + '(Ton)'}}"  >
              </td>
              <td>
               <button ng-click="addSlot(row)" class="btn btn-primary" ng-disabled="userForm{{$index}}.$invalid" type="button">
                <i class="fa fa-plus"></i>
               </button>
                <button ng-click="removeSlot(table)" class="btn btn-danger" ng-disabled="userForm{{$index}}.$invalid" type="button">
           <i class="fa fa-trash-o"></i>
          </button>
              </td>
             </tr>
             <tr>
              <td colspan="2"></td>
              <td colspan="2">
               <div ng-repeat="(subIndex,subrow) in row.slottable">
                <table class="table table-bordered">
                 <tr>
                  <th>Select</th>
                  <th>Slot<span style="color: red;">*</span></th>
                  <th>Tues<span style="color: red;">*</span></th>
                  <th>Tones<span style="color: red;">*</span></th>
                 </tr>
                 <tbody ng-repeat="(slobIndex, slabrow) in subrow.slotdetails">
                  <tr>
                   <!-- <td>
                    <input type="checkbox" ng-model="slabrow.section" id="section">
                   </td> -->
                    <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="slabrow.section[$index]"><i></i></label></td>
                   <td>
                   
                   <selectivity list="vaoList" property="slabrow.slot"  ng-model="slabrow.slot" name="{{ 'slot' + slobIndex }}" id="slot{{slobIndex+1}}"
         			 form-name="serviceallocationform" validation="required" friendly-name="{{ 'Row' + (slobIndex+1) + '(Slot)'}}" ></selectivity>
         			 
                   <!--  <select class="form-control" name="slot" ng-model="slabrow.slot"
                     ng-options="r.mloCode as r.mloName for r in vaoList" required="true">
                     <option value="" selected="selected">--Select--</option>
                    </select> -->
                   </td>
                   <td>
                    <input type="text" class="form-control text-right" name="{{ 'tues' + slobIndex }}" id="tues{{slobIndex+1}}" ng-model="slabrow.tues" property="slabrow.tues" form-name="serviceallocationform" validation="required|numeric" friendly-name="{{ 'Row' + (slobIndex+1) + '(Tues)'}}">
                   </td>
                   <td>
                    <input type="text" class="form-control text-right"name="{{ 'tons' + slobIndex }}" id="tons{{slobIndex+1}}" ng-model="slabrow.tons" property="slabrow.tons" form-name="serviceallocationform" validation="required|numeric" friendly-name="{{ 'Row' + (slobIndex+1) + '(Tons)'}}" >
                   </td>
                  </tr>
                 </tbody>
                </table>
               </div>
              </td>
              <td colspan="2"></td>
             </tr>
            </tbody>
           </table>
          </div>
          <button ng-click="addRow(table)" class="btn btn-primary" ng-disabled="userForm{{$index}}.$invalid" type="button">
           <i class="fa fa-plus"></i>
          </button>
          <button ng-click="removeRow(table)" class="btn btn-danger" ng-disabled="userForm{{$index}}.$invalid" type="button">
           <i class="fa fa-trash-o"></i>
          </button>
          
         </div>
        </div>
       </div>
       <br>
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-success"  ng-click="onSubmit(serviceallocation, serviceallocationValidateData,serviceallocationform)" ng-if="!serviceallocationValidateData.isEdit">
           <i class="fa fa-save"></i>
           Save
          </button>
          <button class="btn btn-success" ng-click="onSubmit(serviceallocation, serviceallocationValidateData,serviceallocationform)" ng-if="serviceallocationValidateData.isEdit">
           <i class="fa fa-save"></i>
           Update
          </button>
          <button class="btn btn-danger" ng-click="cancel()" type="button">
           <i class="fa fa-close"></i>
           Cancel
          </button>
         </div>
        </div>
       </div>
      </div>
     </div>
    </fieldset>
   </form>
  </div>
 </div>
</div>